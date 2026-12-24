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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q69(k4b k4bVar, String str, TL_account.inputSimStatus inputsimstatus, fz9 fz9Var) {
        this.a = (byte) 28;
        this.b = k4bVar;
        this.d = str;
        this.c = inputsimstatus;
        this.e = fz9Var;
    }

    private final void a() {
        k4b k4bVar = (k4b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.e;
        boolean z = false;
        k4bVar.y = false;
        int currentTime = k4bVar.getConnectionsManager().getCurrentTime();
        boolean z2 = true;
        if (tLObject instanceof TLRPC.Updates) {
            k4bVar.w = 0;
            k4bVar.h = currentTime;
            k4bVar.S = "ok";
            k4bVar.b((TLRPC.Updates) tLObject, "report");
            if (k4bVar.c != null && k4bVar.c.restricted) {
                k4bVar.S = "restricted";
            }
            z = true;
        } else {
            if (tL_error != null) {
                k4bVar.v("report error " + tL_error.text);
                String h = m4b.h(tL_error);
                if (h != null) {
                    k4bVar.S = h;
                }
                String str = tL_error.text;
                if (str == null || !str.startsWith("FLOOD_WAIT_")) {
                    int i = tL_error.code;
                    if (i == 400 || i == 403 || "SIM_BIND_NOT_IN_SCOPE".equals(tL_error.text) || "SIM_BIND_MOBILE_REQUIRED".equals(tL_error.text)) {
                        z2 = false;
                        z = true;
                    } else {
                        k4bVar.w = currentTime + 60;
                    }
                } else {
                    k4bVar.s = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                }
            }
            z2 = false;
        }
        if (z) {
            k4bVar.f.remove(inputsimstatus);
        }
        k4bVar.D();
        kyc kycVar = k4bVar.L;
        if (kycVar != null && k4bVar.K == inputsimstatus.seq) {
            k4bVar.L = null;
            k4bVar.K = 0L;
            kycVar.a(Boolean.valueOf(z2));
        }
        if (z) {
            k4bVar.m();
        }
    }

    private final void b() {
        TL_account.inputSimStatus inputsimstatus;
        k4b k4bVar = (k4b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        fz9 fz9Var = (fz9) this.e;
        String str = "fallback";
        if (!(tLObject instanceof TL_account.simBindNonce)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            sb.append(tL_error != null ? tL_error.text : null);
            k4bVar.v(sb.toString());
            if (tL_error != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error.text)) {
                str = tL_error.text;
            }
            fz9Var.a(str);
            return;
        }
        String str2 = ((TL_account.simBindNonce) tLObject).nonce;
        o4b d = p4b.d(k4bVar.d, a.b, k4bVar.a());
        if (!d.b && (inputsimstatus = d.a) != null && (inputsimstatus.status instanceof TL_account.simMatchStatusMatched) && !inputsimstatus.ambiguous) {
            if (((inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? -1 : inputsimstatus.matched_subscription_id) > 0) {
                inputsimstatus.trigger = k4bVar.a ? "recovery" : "bind";
                inputsimstatus.seq = k4bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                TLMethod_account_confirmSimBindNative tLMethod_account_confirmSimBindNative = new TLMethod_account_confirmSimBindNative();
                tLMethod_account_confirmSimBindNative.nonce = str2;
                tLMethod_account_confirmSimBindNative.status = inputsimstatus;
                k4bVar.getConnectionsManager().sendRequest(tLMethod_account_confirmSimBindNative, new xk2((Object) k4bVar, (Object) inputsimstatus, (Object) fz9Var, true, (Object) str2, (byte) 5), 2);
                return;
            }
        }
        k4bVar.v("native: no match on the live check");
        fz9Var.a("fallback");
    }

    /* JADX WARN: Code restructure failed: missing block: B:278:0x0734, code lost:
    
        if (r7 < 0.0d) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0863, code lost:
    
        if (r4 == null) goto L281;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri fromFile;
        int indexOf;
        double d;
        int a;
        String str = null;
        r4 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        char c = 1;
        r5 = true;
        boolean z = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                RectF rectF = ProfileActivity.o7;
                if (cn.G1(profileActivity.getParentActivity())) {
                    voc.N0(profileActivity.getParentActivity(), profileActivity, strArr[0], str2, str3, new c52(profileActivity, (byte) 7), null);
                    return;
                }
                return;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF2 = ProfileActivity.o7;
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    profileActivity2.getClass();
                    d61.b0(profileActivity2).g0(tL_error, false);
                }
                if (profileActivity2.z4 == iArr[0]) {
                    profileActivity2.z4 = 0;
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
                        Toast.makeText(activity, xo6.M0(2131751028, null), 0).show();
                        return;
                    }
                    return;
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + xo6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                k89 k89Var = (k89) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                hwc hwcVar = (hwc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = k89Var.b;
                profileActivity3.r0.g1--;
                if (tLObject2 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    profileActivity3.getMessagesController().o4(tL_photos_photo.users, false);
                    TLRPC.User a2 = profileActivity3.getMessagesController().a2(Long.valueOf(hwcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.r0.Z0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (a2 != null) {
                            a2.photo.photo_id = tL_photos_photo.photo.id;
                            hwcVar.v(a2);
                            hwcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                w89 w89Var = (w89) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity4 = w89Var.c.e;
                profileActivity4.T3(null);
                if (!(tLObject3 instanceof TL_fragment.TL_collectibleInfo)) {
                    d61.e0(tL_error2);
                    return;
                }
                TLObject a22 = profileActivity4.h1 != 0 ? profileActivity4.getMessagesController().a2(Long.valueOf(profileActivity4.h1)) : profileActivity4.getMessagesController().N0(Long.valueOf(profileActivity4.i1));
                if (profileActivity4.getParentActivity() != null) {
                    h05.a(profileActivity4.getParentActivity(), 0, tL_username.username, a22, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity4.D0);
                    return;
                }
                return;
            case 5:
                final ob9 ob9Var = (ob9) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                w85 w85Var = (w85) this.d;
                final View view = (View) this.e;
                dza dzaVar = ob9Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    w85Var.i(savedStarGift, true, false);
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift.stargift = ob9Var.e.h(savedStarGift);
                    tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(ob9Var.b).sendRequest(tLMethod_payments_saveStarGift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (ob9Var.e.r(savedStarGift, z3, false)) {
                    new rb9(ob9Var.getContext(), dzaVar.c, savedStarGift, ob9Var.c, new cyc() { // from class: ib9
                        @Override // cyc
                        public final Object run() {
                            ((w85) view).d(z3, true);
                            ob9 ob9Var2 = ob9.this;
                            ob9Var2.f.B0(0);
                            return d61.b0(ob9Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    ax2.v(null, 2131749747, d61.b0(dzaVar.a), R.raw.ic_unpin, 36);
                } else {
                    d61.b0(dzaVar.a).I(R.raw.ic_pin, xo6.M0(2131749954, null), xo6.M0(2131749955, null)).j();
                }
                ((w85) view).d(z3, true);
                ob9Var.f.B0(0);
                return;
            case 6:
                uuc uucVar = (uuc) this.b;
                eh9 eh9Var = (eh9) this.c;
                lyc lycVar = (lyc) this.d;
                kyc kycVar = (kyc) this.e;
                if (eh9.d(uucVar.getParentActivity())) {
                    eh9Var.e();
                    ro8 ro8Var = new ro8(10, false, false, null);
                    ro8Var.M = (byte) 1;
                    ro8Var.N = false;
                    ro8Var.I = false;
                    ro8Var.b0 = new xh8(lycVar, uucVar, kycVar, false, (byte) 2);
                    uucVar.presentFragment(ro8Var);
                    return;
                }
                return;
            case 7:
                String str4 = (String) this.d;
                lyc lycVar2 = (lyc) this.b;
                e eVar = (e) this.c;
                kyc kycVar2 = (kyc) this.e;
                try {
                    Point f1 = cn.f1();
                    Bitmap H = wz5.H(str4, null, f1.x, f1.y, true);
                    if (H != null) {
                        str = eh9.l(H, lycVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
                cn.g3(new ch9(eVar, str, kycVar2));
                return;
            case 8:
                vi9 vi9Var = (vi9) this.b;
                et7 et7Var = (et7) this.c;
                ui9 ui9Var = (ui9) this.d;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = (TLMethod_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = et7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(ui9Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    cn.g3(new q69((Object) vi9Var, (Object) arrayList2, (Object) ui9Var, (Object) tLMethod_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                vi9 vi9Var2 = (vi9) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                ui9 ui9Var2 = (ui9) this.d;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages2 = (TLMethod_messages_sendQuickReplyMessages) this.e;
                int i2 = vi9Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < ui9Var2.a()) {
                    TLMethod_messages_getQuickReplyMessages tLMethod_messages_getQuickReplyMessages = new TLMethod_messages_getQuickReplyMessages();
                    tLMethod_messages_getQuickReplyMessages.shortcut_id = ui9Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_getQuickReplyMessages, new zi8((Object) vi9Var2, (Object) arrayList3, (Object) tLMethod_messages_sendQuickReplyMessages2, (byte) 9));
                    return;
                } else {
                    tLMethod_messages_sendQuickReplyMessages2.id = arrayList3;
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        tLMethod_messages_sendQuickReplyMessages2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_sendQuickReplyMessages2, null);
                    return;
                }
            case 10:
                fg6 fg6Var = (fg6) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                tr9 tr9Var = (tr9) this.e;
                if (fg6Var != null && ((pg6) fg6Var).b.compareTo(eg6.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, tr9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + tr9Var));
                return;
            case 11:
                TLObject tLObject4 = (TLObject) this.b;
                HashMap hashMap = (HashMap) this.c;
                f65 f65Var = (f65) this.d;
                j65 j65Var = (j65) this.e;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList4 = ((TL_stars.resaleStarGifts) tLObject4).gifts;
                    int size = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            TL_stars.StarGift starGift = arrayList4.get(i4);
                            i4++;
                            TL_stars.StarGift starGift2 = starGift;
                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                jl resellAmount = tL_starGiftUnique.getResellAmount(kl.b);
                                d = !resellAmount.l() ? resellAmount.c() : zu9.H0(tL_starGiftUnique.getResellAmount(kl.a).a());
                                break;
                            }
                        }
                    }
                }
                d = -2.0d;
                hashMap.put(Long.valueOf(f65Var.a), Double.valueOf(d));
                long j = f65Var.a;
                ArrayList arrayList5 = j65Var.m1;
                ArrayList arrayList6 = j65Var.l1;
                int size2 = arrayList6.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList6.get(i5);
                        i5++;
                        f65 f65Var2 = (f65) obj;
                        if (f65Var2.a == j) {
                            f65Var2.h = d;
                        }
                    }
                }
                if (j65Var.C0() && j65Var.z1 != 0) {
                    j65Var.G0();
                }
                for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                    if (((f65) arrayList5.get(i6)).a == j) {
                        j65Var.u1.h(i6 + 1, j65.Q1);
                        return;
                    }
                }
                return;
            case 12:
                v5a v5aVar = (v5a) this.b;
                y6a y6aVar = (y6a) this.c;
                y6a y6aVar2 = (y6a) this.d;
                Handler handler = (Handler) this.e;
                if (v5aVar.W0 && v5aVar.z0 == 0 && v5aVar.w0) {
                    v5aVar.X.g(v5aVar.V, v5aVar.N, false);
                    v5aVar.x0 = false;
                    v5aVar.y0 = false;
                    v5aVar.F0 = 0.0f;
                    v5aVar.z0 = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    v5aVar.A0 = elapsedRealtimeNanos;
                    v5aVar.B0 = elapsedRealtimeNanos;
                    v5aVar.N0 = v5aVar.O0;
                    v5aVar.O0 = false;
                    v5aVar.G0 = y6aVar;
                    v5aVar.H0 = y6aVar2;
                    String[] strArr2 = l7a.a;
                    synchronized (l7a.class) {
                        l7a.b();
                        if (y6aVar == y6aVar2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = l7a.a(y6aVar == y6a.b ? 0 : 1);
                    }
                    v5aVar.E0 = a;
                    v5aVar.C0 = ((Math.max(j38.n3, Math.min(j38.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    v5aVar.D0 = (r2 - r5) * 1000000;
                    v5aVar.s.b("synthetic camera switch started: from=" + y6aVar + ", to=" + y6aVar2 + ", expectedWaitMs=" + v5aVar.E0 + ", targetBlurRadiusPx=" + (((v5aVar.X.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((v5aVar.C0 + v5aVar.D0) / 1000000));
                    v5aVar.t0 = -1L;
                    handler.removeCallbacks(v5aVar.d1);
                    handler.post(v5aVar.d1);
                    return;
                }
                return;
            case 13:
                qba qbaVar = (qba) this.b;
                oba obaVar = qbaVar.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ArrayList arrayList8 = qbaVar.i;
                ArrayList arrayList9 = qbaVar.c;
                int i7 = qbaVar.a;
                boolean z4 = qbaVar.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    qbaVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    pq7.v1(i7).o4(tL_messages_savedDialogs.users, false);
                    pq7.v1(i7).h4(tL_messages_savedDialogs.chats, false);
                    et7.a0(i7).q1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    et7.a0(i7).n1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < tL_messages_savedDialogs.dialogs.size(); i8++) {
                        pba b = pba.b(i7, tL_messages_savedDialogs.dialogs.get(i8), tL_messages_savedDialogs.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList9.size()) {
                                if (((pba) arrayList9.get(i9)).a == b.a) {
                                    b.e = ((pba) arrayList9.get(i9)).e;
                                    ((pba) arrayList9.get(i9)).b = b.b;
                                } else {
                                    i9++;
                                }
                            }
                        }
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList8.size()) {
                                arrayList8.add(b);
                                if (b.d()) {
                                    qbaVar.h++;
                                }
                            } else if (((pba) arrayList8.get(i10)).a != b.a) {
                                i10++;
                            }
                        }
                    }
                    qbaVar.f = true;
                    qbaVar.g = tL_messages_savedDialogs.dialogs.size();
                    qbaVar.l();
                    cn.r(obaVar);
                    cn.h3(obaVar, 450L);
                    qbaVar.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    qbaVar.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    pq7.v1(i7).o4(tL_messages_savedDialogsSlice.users, false);
                    pq7.v1(i7).h4(tL_messages_savedDialogsSlice.chats, false);
                    et7.a0(i7).q1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    et7.a0(i7).n1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i11 = 0; i11 < tL_messages_savedDialogsSlice.dialogs.size(); i11++) {
                        pba b2 = pba.b(i7, tL_messages_savedDialogsSlice.dialogs.get(i11), tL_messages_savedDialogsSlice.messages);
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList9.size()) {
                                if (((pba) arrayList9.get(i12)).a == b2.a) {
                                    b2.e = ((pba) arrayList9.get(i12)).e;
                                    ((pba) arrayList9.get(i12)).b = b2.b;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        int i13 = 0;
                        while (true) {
                            if (i13 >= arrayList8.size()) {
                                arrayList8.add(b2);
                                if (b2.d()) {
                                    qbaVar.h++;
                                }
                            } else if (((pba) arrayList8.get(i13)).a != b2.a) {
                                i13++;
                            }
                        }
                    }
                    qbaVar.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList10 = qbaVar.j;
                    int i14 = 0;
                    for (int i15 = 0; i15 < arrayList10.size(); i15++) {
                        if (((pba) arrayList10.get(i15)).b) {
                            i14++;
                        }
                    }
                    if (arrayList8.size() + i14 < qbaVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    qbaVar.f = z;
                    qbaVar.l();
                    cn.r(obaVar);
                    cn.h3(obaVar, 450L);
                    qbaVar.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    qbaVar.e = true;
                    arrayList8.addAll(arrayList7);
                    qbaVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    qbaVar.h = 0;
                    for (int i16 = 0; i16 < arrayList7.size(); i16++) {
                        if (((pba) arrayList7.get(i16)).d()) {
                            qbaVar.h++;
                        }
                    }
                    boolean z5 = qbaVar.f;
                    boolean z6 = arrayList8.size() >= qbaVar.g;
                    qbaVar.f = z6;
                    qbaVar.b = false;
                    if (z6 && !z5) {
                        qbaVar.l();
                    }
                } else if (tL_error3 != null) {
                    qbaVar.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error3.text)) {
                        qbaVar.b = true;
                    }
                }
                if (qbaVar.b != z4) {
                    pq7.v1(i7).d4.edit().putBoolean("savedMessagesUnsupported", qbaVar.b).apply();
                }
                qbaVar.d = false;
                return;
            case 14:
                lfa lfaVar = (lfa) this.b;
                gq3 gq3Var = (gq3) this.c;
                Activity activity2 = (Activity) this.d;
                g76 g76Var = (g76) this.e;
                gq3Var.showDialog(new iq5(activity2, gq3Var.getResourceProvider(), new hw9(lfaVar, gq3Var, (byte) 26)));
                g76Var.v();
                return;
            case 15:
                lfa lfaVar2 = (lfa) this.b;
                gq3 gq3Var2 = (gq3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                g76 g76Var2 = (g76) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                h8c resourceProvider = gq3Var2.getResourceProvider();
                hw9 hw9Var = new hw9(lfaVar2, tL_sponsoredPeer, (byte) 25);
                int i17 = gt9.u1;
                int currentAccount = gq3Var2.getCurrentAccount();
                Activity parentActivity = gq3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
                    tLMethod_messages_reportSponsoredMessage.random_id = bArr;
                    tLMethod_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_messages_reportSponsoredMessage, new qv(parentActivity, resourceProvider, bArr, gq3Var2, hw9Var, currentAccount));
                }
                g76Var2.v();
                return;
            case 16:
                eqa eqaVar = (eqa) this.b;
                qpa qpaVar = (qpa) this.c;
                File file2 = (File) this.d;
                fi7 fi7Var = (fi7) this.e;
                TLRPC.Document I0 = qpaVar.m.I0();
                if (I0.thumbs.isEmpty() || (I0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = wz5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            I0.thumbs.clear();
                            I0.thumbs.add(wz5.V(H2, 90.0f, 90.0f, 55, qpaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        I0.thumbs.clear();
                        tk4.g(e3, true);
                    }
                }
                cn.g3(new tz7((Object) eqaVar, (Object) qpaVar, (Object) file2, (Object) I0, (Object) fi7Var, (byte) 25));
                return;
            case 17:
                eqa eqaVar2 = (eqa) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                qpa qpaVar2 = (qpa) this.e;
                String str6 = (String) this.d;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    x57 mediaDataController = eqaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.M.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.R.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) qpaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList11 = (ArrayList) eqaVar2.a.remove(str6);
                if (arrayList11 == null || arrayList11.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    eqaVar2.getMessagesStorage().v1(((qpa) arrayList11.get(0)).m.k, null, null, false);
                }
                bga secretChatHelper = eqaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) qpaVar2.d;
                fi7 fi7Var2 = qpaVar2.m;
                secretChatHelper.j(decryptedMessage, fi7Var2.k, qpaVar2.n, null, null, fi7Var2);
                return;
            case 18:
                spa spaVar = (spa) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLMethod_messages_initHistoryImport tLMethod_messages_initHistoryImport = (TLMethod_messages_initHistoryImport) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z7 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                vpa vpaVar = spaVar.b;
                eqa eqaVar3 = vpaVar.q;
                if (!z7) {
                    eqaVar3.H.l(vpaVar.j);
                    eqaVar3.getNotificationCenter().k(j38.x1, Long.valueOf(vpaVar.j), tLMethod_messages_initHistoryImport, tL_error4);
                    return;
                }
                vpaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList12 = vpaVar.f;
                HashSet hashSet = vpaVar.c;
                hashSet.remove(vpaVar.a);
                eqaVar3.getNotificationCenter().k(j38.x1, Long.valueOf(vpaVar.j));
                if (hashSet.isEmpty()) {
                    TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport = new TLMethod_messages_startHistoryImport();
                    tLMethod_messages_startHistoryImport.peer = vpaVar.g;
                    tLMethod_messages_startHistoryImport.import_id = vpaVar.k;
                    eqaVar3.getConnectionsManager().sendRequest(tLMethod_messages_startHistoryImport, new upa(vpaVar, tLMethod_messages_startHistoryImport));
                }
                vpaVar.n = SystemClock.elapsedRealtime();
                int size3 = arrayList12.size();
                for (int i18 = 0; i18 < size3; i18++) {
                    eqaVar3.getFileLoader().k0(false, 67108864, (String) arrayList12.get(i18), true);
                }
                return;
            case 19:
                ypa ypaVar = (ypa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet = (TLMethod_stickers_createStickerSet) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                zpa zpaVar = ypaVar.b;
                eqa eqaVar4 = zpaVar.o;
                eqaVar4.J.remove(zpaVar.e);
                if (tL_error5 == null) {
                    eqaVar4.getNotificationCenter().k(j38.y1, zpaVar.e);
                } else {
                    eqaVar4.getNotificationCenter().k(j38.y1, zpaVar.e, tLMethod_stickers_createStickerSet, tL_error5);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (eqaVar4.getNotificationCenter().a.indexOfKey(j38.z1) >= 0) {
                        eqaVar4.getNotificationCenter().k(j38.z1, tLObject8);
                        return;
                    } else {
                        eqaVar4.getMediaDataController().j2(null, tLObject8, 2, null, false, false);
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
                    tk4.g(e4, true);
                }
                if (tL_error6 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.z0();
                    uta utaVar = sessionsActivity.a;
                    if (utaVar != null) {
                        utaVar.f();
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
                    tk4.g(e5, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.z0();
                    uta utaVar2 = sessionsActivity2.a;
                    if (utaVar2 != null) {
                        utaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                tta ttaVar = (tta) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                hd1 hd1Var = (hd1) this.e;
                ttaVar.a = tLObject9;
                ttaVar.b = tL_error8;
                hd1Var.run();
                return;
            case 23:
                ((rua) this.b).l0((TLRPC.TL_error) this.c, (TLObject) this.e, (String) this.d);
                return;
            case 24:
                TLObject tLObject10 = (TLObject) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                uw0 uw0Var = (uw0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject10 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    uw0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                uw0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                jxa jxaVar = (jxa) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                rwa rwaVar = (rwa) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                rwaVar.didReceivedNotification(j38.z5, jxaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                a();
                return;
            case 27:
                b();
                return;
            case 28:
                k4b k4bVar = (k4b) this.b;
                String str8 = (String) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.c;
                fz9 fz9Var = (fz9) this.e;
                TLMethod_account_confirmSimBindNative tLMethod_account_confirmSimBindNative = new TLMethod_account_confirmSimBindNative();
                tLMethod_account_confirmSimBindNative.nonce = str8;
                tLMethod_account_confirmSimBindNative.status = inputsimstatus;
                k4bVar.getConnectionsManager().sendRequest(tLMethod_account_confirmSimBindNative, new xk2((Object) k4bVar, (Object) inputsimstatus, (Object) fz9Var, false, (Object) str8, (byte) 5), 2);
                return;
            default:
                meb mebVar = (meb) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
                String str9 = (String) this.d;
                if (tLObject11 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject11;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !mebVar.L && mebVar.g3 == nftitem && TextUtils.equals(mebVar.F2, str9)) {
                        pq7.v1(mebVar.a).o4(tL_payments_uniqueStarGift.users, false);
                        pq7.v1(mebVar.a).h4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        c.T(nftitem.gift, tL_starGiftUnique2);
                        nftitem.gift = tL_starGiftUnique2;
                        mebVar.m2(str9, tL_starGiftUnique2, mebVar.D2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ q69(f38 f38Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = f38Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }

    public /* synthetic */ q69(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ q69(String str, lyc lycVar, e eVar, kyc kycVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = lycVar;
        this.c = eVar;
        this.e = kycVar;
    }
}
