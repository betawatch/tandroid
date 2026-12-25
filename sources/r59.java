// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.car.app.IOnDoneCallback;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_confirmSimBindNative;
import org.telegram.tlgen.TLMethod_messages_getQuickReplyMessages;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;
import org.telegram.tlgen.TLMethod_messages_reportSponsoredMessage;
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class r59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ r59(k3b k3bVar, String str, TL_account.inputSimStatus inputsimstatus, yw9 yw9Var) {
        this.a = (byte) 28;
        this.b = k3bVar;
        this.d = str;
        this.c = inputsimstatus;
        this.e = yw9Var;
    }

    private final void a() {
        k3b k3bVar = (k3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.e;
        boolean z = false;
        k3bVar.y = false;
        int currentTime = k3bVar.getConnectionsManager().getCurrentTime();
        boolean z2 = true;
        if (tLObject instanceof TLRPC.Updates) {
            k3bVar.w = 0;
            k3bVar.h = currentTime;
            k3bVar.S = "ok";
            k3bVar.b((TLRPC.Updates) tLObject, "report");
            if (k3bVar.c != null && k3bVar.c.restricted) {
                k3bVar.S = "restricted";
            }
            z = true;
        } else {
            if (tL_error != null) {
                k3bVar.v("report error " + tL_error.text);
                String h = m3b.h(tL_error);
                if (h != null) {
                    k3bVar.S = h;
                }
                String str = tL_error.text;
                if (str == null || !str.startsWith("FLOOD_WAIT_")) {
                    int i = tL_error.code;
                    if (i == 400 || i == 403 || "SIM_BIND_NOT_IN_SCOPE".equals(tL_error.text) || "SIM_BIND_MOBILE_REQUIRED".equals(tL_error.text)) {
                        z2 = false;
                        z = true;
                    } else {
                        k3bVar.w = currentTime + 60;
                    }
                } else {
                    k3bVar.s = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                }
            }
            z2 = false;
        }
        if (z) {
            k3bVar.f.remove(inputsimstatus);
        }
        k3bVar.D();
        cxc cxcVar = k3bVar.L;
        if (cxcVar != null && k3bVar.K == inputsimstatus.seq) {
            k3bVar.L = null;
            k3bVar.K = 0L;
            cxcVar.a(Boolean.valueOf(z2));
        }
        if (z) {
            k3bVar.m();
        }
    }

    private final void b() {
        TL_account.inputSimStatus inputsimstatus;
        k3b k3bVar = (k3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        yw9 yw9Var = (yw9) this.e;
        String str = "fallback";
        if (!(tLObject instanceof TL_account.simBindNonce)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            sb.append(tL_error != null ? tL_error.text : null);
            k3bVar.v(sb.toString());
            if (tL_error != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error.text)) {
                str = tL_error.text;
            }
            yw9Var.a(str);
            return;
        }
        String str2 = ((TL_account.simBindNonce) tLObject).nonce;
        o3b d = p3b.d(k3bVar.d, a.b, k3bVar.a());
        if (!d.b && (inputsimstatus = d.a) != null && (inputsimstatus.status instanceof TL_account.simMatchStatusMatched) && !inputsimstatus.ambiguous) {
            if (((inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? -1 : inputsimstatus.matched_subscription_id) > 0) {
                inputsimstatus.trigger = k3bVar.a ? "recovery" : "bind";
                inputsimstatus.seq = k3bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                TLMethod_account_confirmSimBindNative tLMethod_account_confirmSimBindNative = new TLMethod_account_confirmSimBindNative();
                tLMethod_account_confirmSimBindNative.nonce = str2;
                tLMethod_account_confirmSimBindNative.status = inputsimstatus;
                k3bVar.getConnectionsManager().sendRequest(tLMethod_account_confirmSimBindNative, new vk2((Object) k3bVar, (Object) inputsimstatus, (Object) yw9Var, true, (Object) str2, (byte) 5), 2);
                return;
            }
        }
        k3bVar.v("native: no match on the live check");
        yw9Var.a("fallback");
    }

    /* JADX WARN: Code restructure failed: missing block: B:279:0x0757, code lost:
    
        if (r8 < 0.0d) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x08ca, code lost:
    
        if (r6 == null) goto L289;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27, types: [int] */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        Uri fromFile;
        int indexOf;
        double d;
        int a;
        int i2;
        int i3;
        int i4;
        byte b = 3;
        String str = null;
        r6 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        boolean z = true;
        r7 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                RectF rectF = ProfileActivity.o7;
                if (cn.G1(profileActivity.getParentActivity())) {
                    onc.N0(profileActivity.getParentActivity(), profileActivity, strArr[0], str2, str3, new a52(profileActivity, (byte) 7), null);
                    return;
                }
                return;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF2 = ProfileActivity.o7;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    i = 0;
                } else {
                    profileActivity2.getClass();
                    i = 0;
                    b61.b0(profileActivity2).g0(tL_error, false);
                }
                if (profileActivity2.z4 == iArr[i]) {
                    profileActivity2.z4 = i;
                    return;
                }
                return;
            case 2:
                ef efVar = (ef) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF3 = ProfileActivity.o7;
                try {
                    efVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, uo6.M0(2131751028, null), 0).show();
                        return;
                    }
                    return;
                }
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i5 >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + uo6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                n79 n79Var = (n79) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                yuc yucVar = (yuc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = n79Var.b;
                profileActivity3.r0.g1--;
                if (tLObject2 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    profileActivity3.getMessagesController().p4(tL_photos_photo.users, false);
                    TLRPC.User b2 = profileActivity3.getMessagesController().b2(Long.valueOf(yucVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.r0.Z0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (b2 != null) {
                            b2.photo.photo_id = tL_photos_photo.photo.id;
                            yucVar.v(b2);
                            yucVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                z79 z79Var = (z79) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity4 = z79Var.c.e;
                profileActivity4.T3(null);
                if (!(tLObject3 instanceof TL_fragment.TL_collectibleInfo)) {
                    b61.e0(tL_error2);
                    return;
                }
                TLObject b22 = profileActivity4.h1 != 0 ? profileActivity4.getMessagesController().b2(Long.valueOf(profileActivity4.h1)) : profileActivity4.getMessagesController().O0(Long.valueOf(profileActivity4.i1));
                if (profileActivity4.getParentActivity() != null) {
                    f05.a(profileActivity4.getParentActivity(), 0, tL_username.username, b22, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity4.D0);
                    return;
                }
                return;
            case 5:
                final pa9 pa9Var = (pa9) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                u85 u85Var = (u85) this.d;
                final View view = (View) this.e;
                dya dyaVar = pa9Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    u85Var.i(savedStarGift, true, false);
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift.stargift = pa9Var.e.h(savedStarGift);
                    tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(pa9Var.b).sendRequest(tLMethod_payments_saveStarGift, null, 64);
                }
                boolean z3 = savedStarGift.pinned_to_top;
                final boolean z4 = !z3;
                if (pa9Var.e.r(savedStarGift, z4, false)) {
                    new sa9(pa9Var.getContext(), dyaVar.c, savedStarGift, pa9Var.c, new uwc() { // from class: ja9
                        @Override // uwc
                        public final Object run() {
                            ((u85) view).d(z4, true);
                            pa9 pa9Var2 = pa9.this;
                            pa9Var2.f.B0(0);
                            return b61.b0(pa9Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z3) {
                    yw2.v(null, 2131749746, b61.b0(dyaVar.a), R.raw.ic_unpin, 36);
                } else {
                    b61.b0(dyaVar.a).I(R.raw.ic_pin, uo6.M0(2131749953, null), uo6.M0(2131749954, null)).j();
                }
                ((u85) view).d(z4, true);
                pa9Var.f.B0(0);
                return;
            case 6:
                ltc ltcVar = (ltc) this.b;
                dg9 dg9Var = (dg9) this.c;
                dxc dxcVar = (dxc) this.d;
                cxc cxcVar = (cxc) this.e;
                if (dg9.d(ltcVar.getParentActivity())) {
                    dg9Var.e();
                    rn8 rn8Var = new rn8(10, false, false, null);
                    rn8Var.M = (byte) 1;
                    rn8Var.N = false;
                    rn8Var.I = false;
                    rn8Var.b0 = new xg8(dxcVar, ltcVar, cxcVar, false, (byte) 2);
                    ltcVar.presentFragment(rn8Var);
                    return;
                }
                return;
            case 7:
                String str4 = (String) this.d;
                dxc dxcVar2 = (dxc) this.b;
                e eVar = (e) this.c;
                cxc cxcVar2 = (cxc) this.e;
                try {
                    Point f1 = cn.f1();
                    Bitmap H = sz5.H(str4, null, f1.x, f1.y, true);
                    if (H != null) {
                        str = dg9.l(H, dxcVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
                cn.g3(new bg9(eVar, str, cxcVar2));
                return;
            case 8:
                vh9 vh9Var = (vh9) this.b;
                qs7 qs7Var = (qs7) this.c;
                uh9 uh9Var = (uh9) this.d;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = (TLMethod_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        int i6 = 0;
                        sQLiteCursor = qs7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(uh9Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(i6)));
                            i6 = 0;
                        }
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    cn.g3(new r59((Object) vh9Var, (Object) arrayList2, (Object) uh9Var, (Object) tLMethod_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                vh9 vh9Var2 = (vh9) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                uh9 uh9Var2 = (uh9) this.d;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages2 = (TLMethod_messages_sendQuickReplyMessages) this.e;
                int i7 = vh9Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < uh9Var2.a()) {
                    TLMethod_messages_getQuickReplyMessages tLMethod_messages_getQuickReplyMessages = new TLMethod_messages_getQuickReplyMessages();
                    tLMethod_messages_getQuickReplyMessages.shortcut_id = uh9Var2.a;
                    ConnectionsManager.getInstance(i7).sendRequest(tLMethod_messages_getQuickReplyMessages, new q39(vh9Var2, arrayList3, tLMethod_messages_sendQuickReplyMessages2, (byte) 6));
                    return;
                } else {
                    tLMethod_messages_sendQuickReplyMessages2.id = arrayList3;
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        tLMethod_messages_sendQuickReplyMessages2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i7).sendRequest(tLMethod_messages_sendQuickReplyMessages2, null);
                    return;
                }
            case 10:
                cg6 cg6Var = (cg6) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                tq9 tq9Var = (tq9) this.e;
                if (cg6Var != null && ((mg6) cg6Var).b.compareTo(bg6.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, tq9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + tq9Var));
                return;
            case 11:
                TLObject tLObject4 = (TLObject) this.b;
                HashMap hashMap = (HashMap) this.c;
                c65 c65Var = (c65) this.d;
                g65 g65Var = (g65) this.e;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList4 = ((TL_stars.resaleStarGifts) tLObject4).gifts;
                    int size = arrayList4.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size) {
                            TL_stars.StarGift starGift = arrayList4.get(i9);
                            i9++;
                            TL_stars.StarGift starGift2 = starGift;
                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                jl resellAmount = tL_starGiftUnique.getResellAmount(kl.b);
                                d = !resellAmount.l() ? resellAmount.c() : zt9.F0(tL_starGiftUnique.getResellAmount(kl.a).a());
                                break;
                            }
                        }
                    }
                }
                d = -2.0d;
                hashMap.put(Long.valueOf(c65Var.a), Double.valueOf(d));
                long j = c65Var.a;
                i01 i01Var = g65Var.t1;
                ArrayList arrayList5 = g65Var.m1;
                ArrayList arrayList6 = g65Var.l1;
                int size2 = arrayList6.size();
                int i10 = 0;
                while (true) {
                    if (i10 < size2) {
                        Object obj = arrayList6.get(i10);
                        i10++;
                        c65 c65Var2 = (c65) obj;
                        if (c65Var2.a == j) {
                            c65Var2.i = d;
                        }
                    }
                }
                if (g65Var.C0() && g65Var.y1 != 0) {
                    ArrayList arrayList7 = new ArrayList(arrayList5.size());
                    int size3 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj2 = arrayList5.get(i11);
                        i11++;
                        arrayList7.add(Long.valueOf(((c65) obj2).a));
                    }
                    g65Var.B0();
                    if (arrayList7.isEmpty() != arrayList5.isEmpty()) {
                        i01Var.f();
                    } else {
                        wd8.a(new x82(g65Var, arrayList7, b), true).b(new ci3(g65Var));
                    }
                }
                for (int i12 = 0; i12 < arrayList5.size(); i12++) {
                    if (((c65) arrayList5.get(i12)).a == j) {
                        i01Var.h(i12 + 1, g65.W1);
                        return;
                    }
                }
                return;
            case 12:
                u4a u4aVar = (u4a) this.b;
                y5a y5aVar = (y5a) this.c;
                y5a y5aVar2 = (y5a) this.d;
                Handler handler = (Handler) this.e;
                if (u4aVar.W0 && u4aVar.z0 == 0 && u4aVar.w0) {
                    u4aVar.X.g(u4aVar.V, u4aVar.N, false);
                    u4aVar.x0 = false;
                    u4aVar.y0 = false;
                    u4aVar.F0 = 0.0f;
                    u4aVar.z0 = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    u4aVar.A0 = elapsedRealtimeNanos;
                    u4aVar.B0 = elapsedRealtimeNanos;
                    u4aVar.N0 = u4aVar.O0;
                    u4aVar.O0 = false;
                    u4aVar.i2 = 0L;
                    u4aVar.h2 = 0L;
                    u4aVar.g2 = 0L;
                    u4aVar.f2 = 0L;
                    u4aVar.G0 = y5aVar;
                    u4aVar.H0 = y5aVar2;
                    String[] strArr2 = l6a.a;
                    synchronized (l6a.class) {
                        l6a.b();
                        if (y5aVar == y5aVar2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = l6a.a(y5aVar == y5a.b ? 0 : 1);
                    }
                    u4aVar.E0 = a;
                    u4aVar.C0 = ((Math.max(v28.n3, Math.min(v28.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    u4aVar.D0 = (r2 - r3) * 1000000;
                    u4aVar.s.b("synthetic camera switch started: from=" + y5aVar + ", to=" + y5aVar2 + ", expectedWaitMs=" + u4aVar.E0 + ", targetBlurRadiusPx=" + (((u4aVar.X.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((u4aVar.C0 + u4aVar.D0) / 1000000));
                    u4aVar.t0 = -1L;
                    handler.removeCallbacks(u4aVar.d1);
                    handler.post(u4aVar.d1);
                    return;
                }
                return;
            case 13:
                qaa qaaVar = (qaa) this.b;
                oaa oaaVar = qaaVar.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ArrayList arrayList9 = qaaVar.i;
                ?? r6 = qaaVar.c;
                int i13 = qaaVar.a;
                boolean z5 = qaaVar.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    qaaVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    cq7.w1(i13).p4(tL_messages_savedDialogs.users, false);
                    cq7.w1(i13).i4(tL_messages_savedDialogs.chats, false);
                    qs7.a0(i13).q1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    qs7.a0(i13).n1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    int i14 = 0;
                    while (i14 < tL_messages_savedDialogs.dialogs.size()) {
                        paa b3 = paa.b(i13, tL_messages_savedDialogs.dialogs.get(i14), tL_messages_savedDialogs.messages);
                        ?? r11 = r8;
                        while (true) {
                            if (r11 < r6.size()) {
                                i3 = i13;
                                if (((paa) r6.get(r11)).a == b3.a) {
                                    b3.e = ((paa) r6.get(r11)).e;
                                    ((paa) r6.get(r11)).b = b3.b;
                                } else {
                                    i13 = i3;
                                    r11++;
                                }
                            } else {
                                i3 = i13;
                            }
                        }
                        while (true) {
                            if (i4 < arrayList9.size()) {
                                i4 = ((paa) arrayList9.get(i4)).a != b3.a ? i4 + 1 : 0;
                            } else {
                                arrayList9.add(b3);
                                if (b3.d()) {
                                    qaaVar.h++;
                                }
                            }
                        }
                        i14++;
                        i13 = i3;
                        r8 = false;
                    }
                    qaaVar.f = true;
                    qaaVar.g = tL_messages_savedDialogs.dialogs.size();
                    qaaVar.l();
                    cn.r(oaaVar);
                    cn.h3(oaaVar, 450L);
                    qaaVar.b = false;
                } else {
                    int i15 = i13;
                    if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                        qaaVar.e = true;
                        TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                        cq7.w1(i15).p4(tL_messages_savedDialogsSlice.users, false);
                        cq7.w1(i15).i4(tL_messages_savedDialogsSlice.chats, false);
                        qs7.a0(i15).q1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                        qs7.a0(i15).n1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                        int i16 = 0;
                        while (i16 < tL_messages_savedDialogsSlice.dialogs.size()) {
                            int i17 = i15;
                            paa b4 = paa.b(i17, tL_messages_savedDialogsSlice.dialogs.get(i16), tL_messages_savedDialogsSlice.messages);
                            int i18 = 0;
                            while (true) {
                                if (i18 < r6.size()) {
                                    if (((paa) r6.get(i18)).a == b4.a) {
                                        b4.e = ((paa) r6.get(i18)).e;
                                        ((paa) r6.get(i18)).b = b4.b;
                                    } else {
                                        i18++;
                                    }
                                }
                            }
                            while (true) {
                                if (i2 < arrayList9.size()) {
                                    i2 = ((paa) arrayList9.get(i2)).a != b4.a ? i2 + 1 : 0;
                                } else {
                                    arrayList9.add(b4);
                                    if (b4.d()) {
                                        qaaVar.h++;
                                    }
                                }
                            }
                            i16++;
                            i15 = i17;
                        }
                        i13 = i15;
                        qaaVar.g = tL_messages_savedDialogsSlice.count;
                        ArrayList arrayList10 = qaaVar.j;
                        int i19 = 0;
                        for (int i20 = 0; i20 < arrayList10.size(); i20++) {
                            if (((paa) arrayList10.get(i20)).b) {
                                i19++;
                            }
                        }
                        if (arrayList9.size() + i19 < qaaVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                            z2 = false;
                        }
                        qaaVar.f = z2;
                        qaaVar.l();
                        cn.r(oaaVar);
                        cn.h3(oaaVar, 450L);
                        qaaVar.b = false;
                    } else {
                        i13 = i15;
                        if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                            qaaVar.e = true;
                            arrayList9.addAll(arrayList8);
                            qaaVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                            qaaVar.h = 0;
                            for (int i21 = 0; i21 < arrayList8.size(); i21++) {
                                if (((paa) arrayList8.get(i21)).d()) {
                                    qaaVar.h++;
                                }
                            }
                            boolean z6 = qaaVar.f;
                            boolean z7 = arrayList9.size() >= qaaVar.g;
                            qaaVar.f = z7;
                            qaaVar.b = false;
                            if (z7 && !z6) {
                                qaaVar.l();
                            }
                        } else if (tL_error3 != null) {
                            qaaVar.e = true;
                            if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error3.text)) {
                                qaaVar.b = true;
                            }
                        }
                    }
                }
                if (qaaVar.b != z5) {
                    cq7.w1(i13).d4.edit().putBoolean("savedMessagesUnsupported", qaaVar.b).apply();
                }
                qaaVar.d = false;
                return;
            case 14:
                lea leaVar = (lea) this.b;
                eq3 eq3Var = (eq3) this.c;
                Activity activity2 = (Activity) this.d;
                d76 d76Var = (d76) this.e;
                eq3Var.showDialog(new eq5(activity2, eq3Var.getResourceProvider(), new qy9(leaVar, eq3Var, (byte) 22)));
                d76Var.v();
                return;
            case 15:
                lea leaVar2 = (lea) this.b;
                eq3 eq3Var2 = (eq3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                d76 d76Var2 = (d76) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                z6c resourceProvider = eq3Var2.getResourceProvider();
                qy9 qy9Var = new qy9(leaVar2, tL_sponsoredPeer, (byte) 21);
                int i22 = gs9.u1;
                int currentAccount = eq3Var2.getCurrentAccount();
                Activity parentActivity = eq3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
                    tLMethod_messages_reportSponsoredMessage.random_id = bArr;
                    tLMethod_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_messages_reportSponsoredMessage, new qv(parentActivity, resourceProvider, bArr, eq3Var2, qy9Var, currentAccount));
                }
                d76Var2.v();
                return;
            case 16:
                epa epaVar = (epa) this.b;
                qoa qoaVar = (qoa) this.c;
                File file2 = (File) this.d;
                qh7 qh7Var = (qh7) this.e;
                TLRPC.Document I0 = qoaVar.m.I0();
                if (I0.thumbs.isEmpty() || (I0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = sz5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            I0.thumbs.clear();
                            I0.thumbs.add(sz5.V(H2, 90.0f, 90.0f, 55, qoaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        I0.thumbs.clear();
                        rk4.g(e3, true);
                    }
                }
                cn.g3(new fz7((Object) epaVar, (Object) qoaVar, (Object) file2, (Object) I0, (Object) qh7Var, (byte) 25));
                return;
            case 17:
                epa epaVar2 = (epa) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                qoa qoaVar2 = (qoa) this.e;
                String str6 = (String) this.d;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    i57 mediaDataController = epaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.M.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.R.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) qoaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    z = false;
                }
                ArrayList arrayList11 = (ArrayList) epaVar2.a.remove(str6);
                if (arrayList11 == null || arrayList11.isEmpty()) {
                    return;
                }
                if (z) {
                    epaVar2.getMessagesStorage().v1(((qoa) arrayList11.get(0)).m.k, null, null, false);
                }
                bfa secretChatHelper = epaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) qoaVar2.d;
                qh7 qh7Var2 = qoaVar2.m;
                secretChatHelper.j(decryptedMessage, qh7Var2.k, qoaVar2.n, null, null, qh7Var2);
                return;
            case 18:
                soa soaVar = (soa) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLMethod_messages_initHistoryImport tLMethod_messages_initHistoryImport = (TLMethod_messages_initHistoryImport) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z8 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                voa voaVar = soaVar.b;
                epa epaVar3 = voaVar.q;
                if (!z8) {
                    epaVar3.H.l(voaVar.j);
                    epaVar3.getNotificationCenter().k(v28.x1, Long.valueOf(voaVar.j), tLMethod_messages_initHistoryImport, tL_error4);
                    return;
                }
                voaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList12 = voaVar.f;
                HashSet hashSet = voaVar.c;
                hashSet.remove(voaVar.a);
                epaVar3.getNotificationCenter().k(v28.x1, Long.valueOf(voaVar.j));
                if (hashSet.isEmpty()) {
                    TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport = new TLMethod_messages_startHistoryImport();
                    tLMethod_messages_startHistoryImport.peer = voaVar.g;
                    tLMethod_messages_startHistoryImport.import_id = voaVar.k;
                    epaVar3.getConnectionsManager().sendRequest(tLMethod_messages_startHistoryImport, new uoa(voaVar, tLMethod_messages_startHistoryImport));
                }
                voaVar.n = SystemClock.elapsedRealtime();
                int size4 = arrayList12.size();
                for (int i23 = 0; i23 < size4; i23++) {
                    epaVar3.getFileLoader().k0(false, 67108864, (String) arrayList12.get(i23), true);
                }
                return;
            case 19:
                yoa yoaVar = (yoa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet = (TLMethod_stickers_createStickerSet) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                zoa zoaVar = yoaVar.b;
                epa epaVar4 = zoaVar.o;
                epaVar4.J.remove(zoaVar.e);
                if (tL_error5 == null) {
                    epaVar4.getNotificationCenter().k(v28.y1, zoaVar.e);
                } else {
                    epaVar4.getNotificationCenter().k(v28.y1, zoaVar.e, tLMethod_stickers_createStickerSet, tL_error5);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (epaVar4.getNotificationCenter().a.indexOfKey(v28.z1) >= 0) {
                        epaVar4.getNotificationCenter().k(v28.z1, tLObject8);
                        return;
                    } else {
                        epaVar4.getMediaDataController().j2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ef efVar2 = (ef) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    efVar2.dismiss();
                } catch (Exception e4) {
                    rk4.g(e4, true);
                }
                if (tL_error6 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.z0();
                    tsa tsaVar = sessionsActivity.a;
                    if (tsaVar != null) {
                        tsaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ef efVar3 = (ef) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    efVar3.dismiss();
                } catch (Exception e5) {
                    rk4.g(e5, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.z0();
                    tsa tsaVar2 = sessionsActivity2.a;
                    if (tsaVar2 != null) {
                        tsaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ssa ssaVar = (ssa) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                fd1 fd1Var = (fd1) this.e;
                ssaVar.a = tLObject9;
                ssaVar.b = tL_error8;
                fd1Var.run();
                return;
            case 23:
                ((rta) this.b).l0((TLRPC.TL_error) this.c, (TLObject) this.e, (String) this.d);
                return;
            case 24:
                TLObject tLObject10 = (TLObject) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                tw0 tw0Var = (tw0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject10 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    tw0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                tw0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                jwa jwaVar = (jwa) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                rva rvaVar = (rva) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                rvaVar.didReceivedNotification(v28.z5, jwaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                a();
                return;
            case 27:
                b();
                return;
            case 28:
                k3b k3bVar = (k3b) this.b;
                String str8 = (String) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.c;
                yw9 yw9Var = (yw9) this.e;
                TLMethod_account_confirmSimBindNative tLMethod_account_confirmSimBindNative = new TLMethod_account_confirmSimBindNative();
                tLMethod_account_confirmSimBindNative.nonce = str8;
                tLMethod_account_confirmSimBindNative.status = inputsimstatus;
                k3bVar.getConnectionsManager().sendRequest(tLMethod_account_confirmSimBindNative, new vk2((Object) k3bVar, (Object) inputsimstatus, (Object) yw9Var, false, (Object) str8, (byte) 5), 2);
                return;
            default:
                ndb ndbVar = (ndb) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
                String str9 = (String) this.d;
                if (tLObject11 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject11;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !ndbVar.L && ndbVar.g3 == nftitem && TextUtils.equals(ndbVar.F2, str9)) {
                        cq7.w1(ndbVar.a).p4(tL_payments_uniqueStarGift.users, false);
                        cq7.w1(ndbVar.a).i4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        c.T(nftitem.gift, tL_starGiftUnique2);
                        nftitem.gift = tL_starGiftUnique2;
                        ndbVar.m2(str9, tL_starGiftUnique2, ndbVar.D2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ r59(r28 r28Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = r28Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }

    public /* synthetic */ r59(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ r59(String str, dxc dxcVar, e eVar, cxc cxcVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = dxcVar;
        this.c = eVar;
        this.e = cxcVar;
    }
}
