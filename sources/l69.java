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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l69(c4b c4bVar, String str, TL_account.inputSimStatus inputsimstatus, rx9 rx9Var) {
        this.a = (byte) 27;
        this.b = c4bVar;
        this.d = str;
        this.c = inputsimstatus;
        this.e = rx9Var;
    }

    private final void a() {
        TL_account.inputSimStatus inputsimstatus;
        c4b c4bVar = (c4b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        rx9 rx9Var = (rx9) this.e;
        String str = "fallback";
        if (!(tLObject instanceof shc)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            sb.append(tL_error != null ? tL_error.text : null);
            c4bVar.v(sb.toString());
            if (tL_error != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error.text)) {
                str = tL_error.text;
            }
            rx9Var.a(str);
            return;
        }
        String str2 = ((shc) tLObject).nonce;
        g4b d = h4b.d(c4bVar.d, a.b, c4bVar.a());
        if (!d.b && (inputsimstatus = d.a) != null && inputsimstatus.status == w8c.a && !inputsimstatus.ambiguous) {
            if (((inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? -1 : inputsimstatus.matched_subscription_id) > 0) {
                inputsimstatus.trigger = c4bVar.a ? "recovery" : "bind";
                inputsimstatus.seq = c4bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                prc prcVar = new prc();
                prcVar.nonce = str2;
                prcVar.status = inputsimstatus;
                c4bVar.getConnectionsManager().sendRequest(prcVar, new ok2((Object) c4bVar, (Object) inputsimstatus, (Object) rx9Var, true, (Object) str2, (byte) 5), 2);
                return;
            }
        }
        c4bVar.v("native: no match on the live check");
        rx9Var.a("fallback");
    }

    private final void b() {
        geb gebVar = (geb) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        String str = (String) this.d;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !gebVar.L && gebVar.g3 == nftitem && TextUtils.equals(gebVar.F2, str)) {
                kq7.w1(gebVar.a).q4(tL_payments_uniqueStarGift.users, false);
                kq7.w1(gebVar.a).j4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                c.T(nftitem.gift, tL_starGiftUnique);
                nftitem.gift = tL_starGiftUnique;
                gebVar.m2(str, tL_starGiftUnique, gebVar.D2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:331:0x0869, code lost:
    
        if (r8 == null) goto L280;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri fromFile;
        int indexOf;
        int a;
        byte b = 24;
        String str = null;
        r8 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        r9 = 1;
        r9 = 1;
        r9 = 1;
        r9 = 1;
        char c = 1;
        char c2 = 1;
        r9 = true;
        boolean z = true;
        r10 = false;
        r10 = false;
        r10 = false;
        r10 = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                RectF rectF = ProfileActivity.o7;
                if (an.G1(profileActivity.getParentActivity())) {
                    a8e.N0(profileActivity.getParentActivity(), profileActivity, strArr[0], str2, str3, new v42(profileActivity, (byte) 7), null);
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
                    x51.b0(profileActivity2).g0(tL_error, false);
                }
                if (profileActivity2.z4 == iArr[0]) {
                    profileActivity2.z4 = 0;
                    return;
                }
                return;
            case 2:
                df dfVar = (df) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF3 = ProfileActivity.o7;
                try {
                    dfVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, qo6.M0(2131751028, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + qo6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                i89 i89Var = (i89) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                mfe mfeVar = (mfe) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = i89Var.b;
                profileActivity3.r0.g1--;
                if (tLObject2 instanceof lpc) {
                    lpc lpcVar = (lpc) tLObject2;
                    profileActivity3.getMessagesController().q4(lpcVar.users, false);
                    TLRPC.User b2 = profileActivity3.getMessagesController().b2(Long.valueOf(mfeVar.n));
                    TLRPC.Photo photo2 = lpcVar.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.r0.Z0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (b2 != null) {
                            b2.photo.photo_id = lpcVar.photo.id;
                            mfeVar.v(b2);
                            mfeVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                t89 t89Var = (t89) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                cgc cgcVar = (cgc) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity4 = t89Var.c.e;
                profileActivity4.T3(null);
                if (!(tLObject3 instanceof TL_fragment.TL_collectibleInfo)) {
                    x51.e0(tL_error2);
                    return;
                }
                TLObject b22 = profileActivity4.h1 != 0 ? profileActivity4.getMessagesController().b2(Long.valueOf(profileActivity4.h1)) : profileActivity4.getMessagesController().O0(Long.valueOf(profileActivity4.i1));
                if (profileActivity4.getParentActivity() != null) {
                    b05.a(profileActivity4.getParentActivity(), 0, cgcVar.username, b22, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity4.D0);
                    return;
                }
                return;
            case 5:
                final kb9 kb9Var = (kb9) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                r85 r85Var = (r85) this.d;
                final View view = (View) this.e;
                uya uyaVar = kb9Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    r85Var.i(savedStarGift, true, false);
                    xed xedVar = new xed();
                    xedVar.stargift = kb9Var.e.h(savedStarGift);
                    xedVar.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(kb9Var.b).sendRequest(xedVar, null, 64);
                }
                boolean z3 = savedStarGift.pinned_to_top;
                final boolean z4 = !z3;
                if (kb9Var.e.r(savedStarGift, z4, false)) {
                    new nb9(kb9Var.getContext(), uyaVar.c, savedStarGift, kb9Var.c, new ihe() { // from class: eb9
                        @Override // ihe
                        public final Object run() {
                            ((r85) view).d(z4, true);
                            kb9 kb9Var2 = kb9.this;
                            kb9Var2.f.B0(0);
                            return x51.b0(kb9Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z3) {
                    sw2.v(null, 2131749746, x51.b0(uyaVar.a), R.raw.ic_unpin, 36);
                } else {
                    x51.b0(uyaVar.a).I(R.raw.ic_pin, qo6.M0(2131749953, null), qo6.M0(2131749954, null)).j();
                }
                ((r85) view).d(z4, true);
                kb9Var.f.B0(0);
                return;
            case 6:
                yde ydeVar = (yde) this.b;
                zg9 zg9Var = (zg9) this.c;
                rhe rheVar = (rhe) this.d;
                qhe qheVar = (qhe) this.e;
                if (zg9.d(ydeVar.getParentActivity())) {
                    zg9Var.e();
                    no8 no8Var = new no8(10, false, false, null);
                    no8Var.M = (byte) 1;
                    no8Var.N = false;
                    no8Var.I = false;
                    no8Var.b0 = new sh8(rheVar, ydeVar, qheVar, false, (byte) 2);
                    ydeVar.presentFragment(no8Var);
                    return;
                }
                return;
            case 7:
                String str4 = (String) this.d;
                rhe rheVar2 = (rhe) this.b;
                e eVar = (e) this.c;
                qhe qheVar2 = (qhe) this.e;
                try {
                    Point f1 = an.f1();
                    Bitmap H = nz5.H(str4, null, f1.x, f1.y, true);
                    if (H != null) {
                        str = zg9.l(H, rheVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
                an.h3(new xg9(eVar, str, qheVar2));
                return;
            case 8:
                pi9 pi9Var = (pi9) this.b;
                at7 at7Var = (at7) this.c;
                oi9 oi9Var = (oi9) this.d;
                cbd cbdVar = (cbd) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = at7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(oi9Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th2;
                    }
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    break;
                }
                sQLiteCursor.dispose();
                an.h3(new l69((Object) pi9Var, (Object) arrayList2, (Object) oi9Var, (Object) cbdVar, (byte) 9));
                return;
            case 9:
                pi9 pi9Var2 = (pi9) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                oi9 oi9Var2 = (oi9) this.d;
                cbd cbdVar2 = (cbd) this.e;
                int i2 = pi9Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < oi9Var2.a()) {
                    r7d r7dVar = new r7d();
                    r7dVar.shortcut_id = oi9Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(r7dVar, new ui8((Object) pi9Var2, (Object) arrayList3, (Object) cbdVar2, (byte) 9));
                    return;
                } else {
                    cbdVar2.id = arrayList3;
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        cbdVar2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i2).sendRequest(cbdVar2, null);
                    return;
                }
            case 10:
                xf6 xf6Var = (xf6) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                nr9 nr9Var = (nr9) this.e;
                if (xf6Var != null && ((hg6) xf6Var).b.compareTo(wf6.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, nr9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + nr9Var));
                return;
            case 11:
                m5a m5aVar = (m5a) this.b;
                r6a r6aVar = (r6a) this.c;
                r6a r6aVar2 = (r6a) this.d;
                Handler handler = (Handler) this.e;
                if (m5aVar.W0 && m5aVar.z0 == 0 && m5aVar.w0) {
                    m5aVar.X.g(m5aVar.V, m5aVar.N, false);
                    m5aVar.x0 = false;
                    m5aVar.y0 = false;
                    m5aVar.F0 = 0.0f;
                    m5aVar.z0 = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    m5aVar.A0 = elapsedRealtimeNanos;
                    m5aVar.B0 = elapsedRealtimeNanos;
                    m5aVar.N0 = m5aVar.O0;
                    m5aVar.O0 = false;
                    m5aVar.i2 = 0L;
                    m5aVar.h2 = 0L;
                    m5aVar.g2 = 0L;
                    m5aVar.f2 = 0L;
                    m5aVar.G0 = r6aVar;
                    m5aVar.H0 = r6aVar2;
                    String[] strArr2 = e7a.a;
                    synchronized (e7a.class) {
                        e7a.b();
                        if (r6aVar == r6aVar2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = e7a.a(r6aVar == r6a.b ? 0 : 1);
                    }
                    m5aVar.E0 = a;
                    m5aVar.C0 = ((Math.max(e38.n3, Math.min(e38.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    m5aVar.D0 = (r3 - r4) * 1000000;
                    m5aVar.s.b("synthetic camera switch started: from=" + r6aVar + ", to=" + r6aVar2 + ", expectedWaitMs=" + m5aVar.E0 + ", targetBlurRadiusPx=" + (((m5aVar.X.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((m5aVar.C0 + m5aVar.D0) / 1000000));
                    m5aVar.t0 = -1L;
                    handler.removeCallbacks(m5aVar.d1);
                    handler.post(m5aVar.d1);
                    return;
                }
                return;
            case 12:
                iba ibaVar = (iba) this.b;
                gba gbaVar = ibaVar.n;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ArrayList arrayList5 = ibaVar.i;
                ArrayList arrayList6 = ibaVar.c;
                int i4 = ibaVar.a;
                boolean z5 = ibaVar.b;
                if (tLObject4 instanceof anc) {
                    ibaVar.e = true;
                    anc ancVar = (anc) tLObject4;
                    kq7.w1(i4).q4(ancVar.users, false);
                    kq7.w1(i4).j4(ancVar.chats, false);
                    at7.b0(i4).r1(ancVar.users, ancVar.chats, true, true);
                    at7.b0(i4).o1(ancVar.messages, false, true, false, 0, false, 3, 0L);
                    for (int i5 = 0; i5 < ancVar.dialogs.size(); i5++) {
                        hba b3 = hba.b(i4, ancVar.dialogs.get(i5), ancVar.messages);
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList6.size()) {
                                if (((hba) arrayList6.get(i6)).a == b3.a) {
                                    b3.e = ((hba) arrayList6.get(i6)).e;
                                    ((hba) arrayList6.get(i6)).b = b3.b;
                                } else {
                                    i6++;
                                }
                            }
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList5.size()) {
                                arrayList5.add(b3);
                                if (b3.d()) {
                                    ibaVar.h++;
                                }
                            } else if (((hba) arrayList5.get(i7)).a != b3.a) {
                                i7++;
                            }
                        }
                    }
                    ibaVar.f = true;
                    ibaVar.g = ancVar.dialogs.size();
                    ibaVar.l();
                    an.r(gbaVar);
                    an.i3(gbaVar, 450L);
                    ibaVar.b = false;
                } else if (tLObject4 instanceof cnc) {
                    ibaVar.e = true;
                    cnc cncVar = (cnc) tLObject4;
                    kq7.w1(i4).q4(cncVar.users, false);
                    kq7.w1(i4).j4(cncVar.chats, false);
                    at7.b0(i4).r1(cncVar.users, cncVar.chats, true, true);
                    at7.b0(i4).o1(cncVar.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < cncVar.dialogs.size(); i8++) {
                        hba b4 = hba.b(i4, cncVar.dialogs.get(i8), cncVar.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList6.size()) {
                                if (((hba) arrayList6.get(i9)).a == b4.a) {
                                    b4.e = ((hba) arrayList6.get(i9)).e;
                                    ((hba) arrayList6.get(i9)).b = b4.b;
                                } else {
                                    i9++;
                                }
                            }
                        }
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList5.size()) {
                                arrayList5.add(b4);
                                if (b4.d()) {
                                    ibaVar.h++;
                                }
                            } else if (((hba) arrayList5.get(i10)).a != b4.a) {
                                i10++;
                            }
                        }
                    }
                    ibaVar.g = cncVar.count;
                    ArrayList arrayList7 = ibaVar.j;
                    int i11 = 0;
                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                        if (((hba) arrayList7.get(i12)).b) {
                            i11++;
                        }
                    }
                    if (arrayList5.size() + i11 < ibaVar.g && cncVar.dialogs.size() != 0) {
                        z = false;
                    }
                    ibaVar.f = z;
                    ibaVar.l();
                    an.r(gbaVar);
                    an.i3(gbaVar, 450L);
                    ibaVar.b = false;
                } else if (tLObject4 instanceof bnc) {
                    ibaVar.e = true;
                    arrayList5.addAll(arrayList4);
                    ibaVar.g = ((bnc) tLObject4).count;
                    ibaVar.h = 0;
                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                        if (((hba) arrayList4.get(i13)).d()) {
                            ibaVar.h++;
                        }
                    }
                    boolean z6 = ibaVar.f;
                    boolean z7 = arrayList5.size() >= ibaVar.g;
                    ibaVar.f = z7;
                    ibaVar.b = false;
                    if (z7 && !z6) {
                        ibaVar.l();
                    }
                } else if (tL_error3 != null) {
                    ibaVar.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error3.text)) {
                        ibaVar.b = true;
                    }
                }
                if (ibaVar.b != z5) {
                    kq7.w1(i4).d4.edit().putBoolean("savedMessagesUnsupported", ibaVar.b).apply();
                }
                ibaVar.d = false;
                return;
            case 13:
                dfa dfaVar = (dfa) this.b;
                zp3 zp3Var = (zp3) this.c;
                Activity activity2 = (Activity) this.d;
                y66 y66Var = (y66) this.e;
                zp3Var.showDialog(new zp5(activity2, zp3Var.getResourceProvider(), new wy9(dfaVar, zp3Var, b)));
                y66Var.v();
                return;
            case 14:
                dfa dfaVar2 = (dfa) this.b;
                zp3 zp3Var2 = (zp3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                y66 y66Var2 = (y66) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                krd resourceProvider = zp3Var2.getResourceProvider();
                wy9 wy9Var = new wy9(dfaVar2, tL_sponsoredPeer, (byte) 23);
                int i14 = zs9.u1;
                int currentAccount = zp3Var2.getCurrentAccount();
                Activity parentActivity = zp3Var2.getParentActivity();
                if (parentActivity != null) {
                    dad dadVar = new dad();
                    dadVar.random_id = bArr;
                    dadVar.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(dadVar, new ov(parentActivity, resourceProvider, bArr, zp3Var2, wy9Var, currentAccount));
                }
                y66Var2.v();
                return;
            case 15:
                wpa wpaVar = (wpa) this.b;
                ipa ipaVar = (ipa) this.c;
                File file2 = (File) this.d;
                vh7 vh7Var = (vh7) this.e;
                TLRPC.Document I0 = ipaVar.m.I0();
                if (I0.thumbs.isEmpty() || (I0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = nz5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            I0.thumbs.clear();
                            I0.thumbs.add(nz5.V(H2, 90.0f, 90.0f, 55, ipaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        I0.thumbs.clear();
                        mk4.g(e3, true);
                    }
                }
                an.h3(new qs7(wpaVar, ipaVar, file2, I0, vh7Var, (byte) 25));
                return;
            case 16:
                wpa wpaVar2 = (wpa) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                ipa ipaVar2 = (ipa) this.e;
                String str6 = (String) this.d;
                if (tLObject5 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    q57 mediaDataController = wpaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.M.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.R.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) ipaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c2 = 0;
                }
                ArrayList arrayList8 = (ArrayList) wpaVar2.a.remove(str6);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (c2 != 0) {
                    wpaVar2.getMessagesStorage().w1(((ipa) arrayList8.get(0)).m.k, null, null, false);
                }
                tfa secretChatHelper = wpaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) ipaVar2.d;
                vh7 vh7Var2 = ipaVar2.m;
                secretChatHelper.j(decryptedMessage, vh7Var2.k, ipaVar2.n, null, null, vh7Var2);
                return;
            case 17:
                kpa kpaVar = (kpa) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                y8d y8dVar = (y8d) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z8 = tLObject6 instanceof hmc;
                npa npaVar = kpaVar.b;
                wpa wpaVar3 = npaVar.q;
                if (!z8) {
                    wpaVar3.H.l(npaVar.j);
                    wpaVar3.getNotificationCenter().k(e38.x1, Long.valueOf(npaVar.j), y8dVar, tL_error4);
                    return;
                }
                npaVar.k = ((hmc) tLObject6).id;
                ArrayList arrayList9 = npaVar.f;
                HashSet hashSet = npaVar.c;
                hashSet.remove(npaVar.a);
                wpaVar3.getNotificationCenter().k(e38.x1, Long.valueOf(npaVar.j));
                if (hashSet.isEmpty()) {
                    rbd rbdVar = new rbd();
                    rbdVar.peer = npaVar.g;
                    rbdVar.import_id = npaVar.k;
                    wpaVar3.getConnectionsManager().sendRequest(rbdVar, new mpa(npaVar, rbdVar));
                }
                npaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i15 = 0; i15 < size; i15++) {
                    wpaVar3.getFileLoader().k0(false, 67108864, (String) arrayList9.get(i15), true);
                }
                return;
            case 18:
                qpa qpaVar = (qpa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                vhd vhdVar = (vhd) this.d;
                TLObject tLObject7 = (TLObject) this.e;
                rpa rpaVar = qpaVar.b;
                wpa wpaVar4 = rpaVar.o;
                wpaVar4.J.remove(rpaVar.e);
                if (tL_error5 == null) {
                    wpaVar4.getNotificationCenter().k(e38.y1, rpaVar.e);
                } else {
                    wpaVar4.getNotificationCenter().k(e38.y1, rpaVar.e, vhdVar, tL_error5);
                }
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    if (wpaVar4.getNotificationCenter().a.indexOfKey(e38.z1) >= 0) {
                        wpaVar4.getNotificationCenter().k(e38.z1, tLObject7);
                        return;
                    } else {
                        wpaVar4.getMediaDataController().j2(null, tLObject7, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 19:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                df dfVar2 = (df) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    dfVar2.dismiss();
                } catch (Exception e4) {
                    mk4.g(e4, true);
                }
                if (tL_error6 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.z0();
                    mta mtaVar = sessionsActivity.a;
                    if (mtaVar != null) {
                        mtaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                df dfVar3 = (df) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    dfVar3.dismiss();
                } catch (Exception e5) {
                    mk4.g(e5, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.z0();
                    mta mtaVar2 = sessionsActivity2.a;
                    if (mtaVar2 != null) {
                        mtaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                lta ltaVar = (lta) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                bd1 bd1Var = (bd1) this.e;
                ltaVar.a = tLObject8;
                ltaVar.b = tL_error8;
                bd1Var.run();
                return;
            case 22:
                ((jua) this.b).m0((TLRPC.TL_error) this.c, (TLObject) this.e, (String) this.d);
                return;
            case 23:
                TLObject tLObject9 = (TLObject) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                pw0 pw0Var = (pw0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject9 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    pw0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                pw0Var.a(Boolean.TRUE, "allowed");
                return;
            case 24:
                bxa bxaVar = (bxa) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                jwa jwaVar = (jwa) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                jwaVar.didReceivedNotification(e38.z5, bxaVar.a, Long.valueOf(-dialog.id));
                return;
            case 25:
                c4b c4bVar = (c4b) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.e;
                c4bVar.y = false;
                int currentTime = c4bVar.getConnectionsManager().getCurrentTime();
                if (tLObject10 instanceof TLRPC.Updates) {
                    c4bVar.w = 0;
                    c4bVar.h = currentTime;
                    c4bVar.S = "ok";
                    c4bVar.b((TLRPC.Updates) tLObject10, "report");
                    if (c4bVar.c != null && c4bVar.c.restricted) {
                        c4bVar.S = "restricted";
                    }
                    z2 = true;
                } else {
                    if (tL_error9 != null) {
                        c4bVar.v("report error " + tL_error9.text);
                        String h = e4b.h(tL_error9);
                        if (h != null) {
                            c4bVar.S = h;
                        }
                        String str8 = tL_error9.text;
                        if (str8 == null || !str8.startsWith("FLOOD_WAIT_")) {
                            int i16 = tL_error9.code;
                            if (i16 != 400 && i16 != 403 && !"SIM_BIND_NOT_IN_SCOPE".equals(tL_error9.text) && !"SIM_BIND_MOBILE_REQUIRED".equals(tL_error9.text)) {
                                c4bVar.w = currentTime + 60;
                            }
                        } else {
                            c4bVar.s = Math.max(60, Utilities.z(tL_error9.text).intValue()) + currentTime;
                        }
                    }
                    c = 0;
                }
                if (c != 0) {
                    c4bVar.f.remove(inputsimstatus);
                }
                c4bVar.D();
                qhe qheVar3 = c4bVar.L;
                if (qheVar3 != null && c4bVar.K == inputsimstatus.seq) {
                    c4bVar.L = null;
                    c4bVar.K = 0L;
                    qheVar3.a(Boolean.valueOf(z2));
                }
                if (c != 0) {
                    c4bVar.m();
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                c4b c4bVar2 = (c4b) this.b;
                String str9 = (String) this.d;
                TL_account.inputSimStatus inputsimstatus2 = (TL_account.inputSimStatus) this.c;
                rx9 rx9Var = (rx9) this.e;
                prc prcVar = new prc();
                prcVar.nonce = str9;
                prcVar.status = inputsimstatus2;
                c4bVar2.getConnectionsManager().sendRequest(prcVar, new ok2((Object) c4bVar2, (Object) inputsimstatus2, (Object) rx9Var, false, (Object) str9, (byte) 5), 2);
                return;
            case 28:
                b();
                return;
            default:
                geb gebVar = (geb) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                v71[] v71VarArr = (v71[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift q1 = gebVar.q1();
                h55.c(gebVar.a).j(q1.gift_id, new yw0(gebVar, q1, starGiftAttribute, v71VarArr, zArr3, (byte) 8));
                return;
        }
    }

    public /* synthetic */ l69(a38 a38Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = a38Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }

    public /* synthetic */ l69(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ l69(String str, rhe rheVar, e eVar, qhe qheVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = rheVar;
        this.c = eVar;
        this.e = qheVar;
    }
}
