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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mr8(m6a m6aVar, bvb bvbVar, zle zleVar, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = m6aVar;
        this.d = bvbVar;
        this.e = zleVar;
        this.c = tLObject;
    }

    private final void a() {
        v4c v4cVar;
        lja ljaVar = (lja) this.b;
        TLObject tLObject = (TLObject) this.c;
        bvb bvbVar = (bvb) this.d;
        tg9 tg9Var = (tg9) this.e;
        String str = "fallback";
        if (!(tLObject instanceof jfd)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            sb.append(bvbVar != null ? bvbVar.text : null);
            ljaVar.v(sb.toString());
            if (bvbVar != null && !"SIM_BIND_UNAVAILABLE".equals(bvbVar.text)) {
                str = bvbVar.text;
            }
            tg9Var.a(str);
            return;
        }
        String str2 = ((jfd) tLObject).nonce;
        n41 m = v4.m(ljaVar.d, a.b, ljaVar.a());
        if (!m.b && (v4cVar = (v4c) m.c) != null && v4cVar.status == yvc.a && !v4cVar.ambiguous) {
            if (((v4cVar == null || (v4cVar.flags & 2) == 0) ? -1 : v4cVar.matched_subscription_id) > 0) {
                v4cVar.trigger = ljaVar.a ? "recovery" : "bind";
                v4cVar.seq = ljaVar.w();
                v4cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                v4cVar.fresh = true;
                bwd bwdVar = new bwd();
                bwdVar.nonce = str2;
                bwdVar.status = v4cVar;
                ljaVar.getConnectionsManager().sendRequest(bwdVar, new uf2((Object) ljaVar, (Object) v4cVar, (Object) tg9Var, true, (Object) str2, (byte) 5), 2);
                return;
            }
        }
        ljaVar.v("native: no match on the live check");
        tg9Var.a("fallback");
    }

    /* JADX WARN: Code restructure failed: missing block: B:331:0x0880, code lost:
    
        if (r7 == null) goto L279;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [int] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        Uri fromFile;
        int indexOf;
        int a;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        byte b = 2;
        String str = null;
        r7 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        r8 = true;
        r8 = true;
        r8 = true;
        r8 = true;
        boolean z3 = true;
        boolean z4 = true;
        r8 = true;
        boolean z5 = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                bvb bvbVar = (bvb) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF = ProfileActivity.o7;
                if (dja.b(xfb.b, tLObject)) {
                    i = 0;
                } else {
                    profileActivity.getClass();
                    i = 0;
                    d41.b0(profileActivity).f0(bvbVar, false);
                }
                if (profileActivity.z4 == iArr[i]) {
                    profileActivity.z4 = i;
                    return;
                }
                return;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                RectF rectF2 = ProfileActivity.o7;
                if (pm.G1(profileActivity2.getParentActivity())) {
                    qaf.R0(profileActivity2.getParentActivity(), profileActivity2, strArr[0], str2, str3, new h12(profileActivity2, (byte) 7), null);
                    return;
                }
                return;
            case 2:
                bf bfVar = (bf) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF3 = ProfileActivity.o7;
                try {
                    bfVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, md6.M0(2131751028, null), 0).show();
                        return;
                    }
                    return;
                }
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i4 >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + md6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                bvb bvbVar2 = (bvb) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                String str4 = (String) this.e;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity3.X2(bvbVar2, tLObject2, str4);
                return;
            case 4:
                zs8 zs8Var = (zs8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                yhf yhfVar = (yhf) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity4 = zs8Var.b;
                profileActivity4.r0.g1--;
                if (tLObject3 instanceof psd) {
                    psd psdVar = (psd) tLObject3;
                    profileActivity4.getMessagesController().o4(psdVar.users, false);
                    w8d b2 = profileActivity4.getMessagesController().b2(Long.valueOf(yhfVar.n));
                    TLRPC.Photo photo2 = psdVar.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity4.r0.Z0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (b2 != null) {
                            b2.photo.photo_id = psdVar.photo.id;
                            yhfVar.v(b2);
                            yhfVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                cm cmVar = (cm) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                wad wadVar = (wad) this.e;
                bvb bvbVar3 = (bvb) this.d;
                ProfileActivity profileActivity5 = ((qt8) cmVar.d).e;
                profileActivity5.T3(null);
                if (!(tLObject4 instanceof kjd)) {
                    d41.c0(bvbVar3);
                    return;
                }
                TLObject b22 = profileActivity5.h1 != 0 ? profileActivity5.getMessagesController().b2(Long.valueOf(profileActivity5.h1)) : profileActivity5.getMessagesController().O0(Long.valueOf(profileActivity5.i1));
                if (profileActivity5.getParentActivity() != null) {
                    eng.a(profileActivity5.getParentActivity(), 0, wadVar.username, b22, (kjd) tLObject4, profileActivity5.D0);
                    return;
                }
                return;
            case 6:
                final uv8 uv8Var = (uv8) this.b;
                btc btcVar = (btc) this.c;
                b05 b05Var = (b05) this.d;
                final View view = (View) this.e;
                cfa cfaVar = uv8Var.a;
                if (btcVar.unsaved) {
                    btcVar.unsaved = false;
                    b05Var.i(btcVar, true, false);
                    bje bjeVar = new bje();
                    bjeVar.stargift = uv8Var.e.h(btcVar);
                    bjeVar.unsave = btcVar.unsaved;
                    ConnectionsManager.getInstance(uv8Var.b).sendRequest(bjeVar, null, 64);
                }
                boolean z6 = btcVar.pinned_to_top;
                final boolean z7 = !z6;
                if (uv8Var.e.r(btcVar, z7, false)) {
                    new wv8(uv8Var.getContext(), cfaVar.c, btcVar, uv8Var.c, new pjf() { // from class: ov8
                        @Override // pjf
                        public final Object run() {
                            ((b05) view).d(z7, true);
                            uv8 uv8Var2 = uv8.this;
                            uv8Var2.f.B0(0);
                            return d41.b0(uv8Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z6) {
                    sr2.u(null, 2131749746, d41.b0(cfaVar.a), R.raw.ic_unpin, 36);
                } else {
                    d41.b0(cfaVar.a).I(R.raw.ic_pin, md6.M0(2131749953, null), md6.M0(2131749954, null)).j();
                }
                ((b05) view).d(z7, true);
                uv8Var.f.B0(0);
                return;
            case 7:
                lgf lgfVar = (lgf) this.b;
                a19 a19Var = (a19) this.c;
                yjf yjfVar = (yjf) this.d;
                xjf xjfVar = (xjf) this.e;
                if (a19.d(lgfVar.getParentActivity())) {
                    a19Var.e();
                    ja8 ja8Var = new ja8(10, false, false, null);
                    ja8Var.M = (byte) 1;
                    ja8Var.N = false;
                    ja8Var.I = false;
                    ja8Var.b0 = new lu6(yjfVar, lgfVar, xjfVar, false, (byte) 11);
                    lgfVar.presentFragment(ja8Var);
                    return;
                }
                return;
            case 8:
                String str5 = (String) this.b;
                yjf yjfVar2 = (yjf) this.c;
                e eVar = (e) this.d;
                xjf xjfVar2 = (xjf) this.e;
                try {
                    Point f1 = pm.f1();
                    Bitmap H = uo5.H(str5, null, f1.x, f1.y, true);
                    if (H != null) {
                        str = a19.l(H, yjfVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
                pm.h3(new y09(eVar, str, xjfVar2));
                return;
            case 9:
                p29 p29Var = (p29) this.b;
                hg7 hg7Var = (hg7) this.c;
                o29 o29Var = (o29) this.d;
                gfe gfeVar = (gfe) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        int i5 = 0;
                        sQLiteCursor = hg7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(o29Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(i5)));
                            i5 = 0;
                        }
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    pm.h3(new mr8((Object) p29Var, (Object) arrayList2, (Object) o29Var, (Object) gfeVar, (byte) 10));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 10:
                p29 p29Var2 = (p29) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                o29 o29Var2 = (o29) this.d;
                gfe gfeVar2 = (gfe) this.e;
                int i6 = p29Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < o29Var2.a()) {
                    sbe sbeVar = new sbe();
                    sbeVar.shortcut_id = o29Var2.a;
                    ConnectionsManager.getInstance(i6).sendRequest(sbeVar, new k58((Object) p29Var2, (Object) arrayList3, (Object) gfeVar2, (byte) 9));
                    return;
                } else {
                    gfeVar2.id = arrayList3;
                    for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                        gfeVar2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i6).sendRequest(gfeVar2, null);
                    return;
                }
            case 11:
                j46 j46Var = (j46) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str6 = (String) this.d;
                xa9 xa9Var = (xa9) this.e;
                if (j46Var != null && ((t46) j46Var).b.compareTo(i46.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str6, xa9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str6, new IllegalStateException("Lifecycle is not at least created when dispatching " + xa9Var));
                return;
            case 12:
                rn9 rn9Var = (rn9) this.b;
                vo9 vo9Var = (vo9) this.c;
                vo9 vo9Var2 = (vo9) this.d;
                Handler handler = (Handler) this.e;
                if (rn9Var.W0 && rn9Var.z0 == 0 && rn9Var.w0) {
                    rn9Var.X.g(rn9Var.V, rn9Var.N, false);
                    rn9Var.x0 = false;
                    rn9Var.y0 = false;
                    rn9Var.F0 = 0.0f;
                    rn9Var.z0 = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    rn9Var.A0 = elapsedRealtimeNanos;
                    rn9Var.B0 = elapsedRealtimeNanos;
                    rn9Var.N0 = rn9Var.O0;
                    rn9Var.O0 = false;
                    rn9Var.i2 = 0L;
                    rn9Var.h2 = 0L;
                    rn9Var.g2 = 0L;
                    rn9Var.f2 = 0L;
                    rn9Var.G0 = vo9Var;
                    rn9Var.H0 = vo9Var2;
                    String[] strArr2 = hp9.a;
                    synchronized (hp9.class) {
                        hp9.b();
                        if (vo9Var == vo9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = hp9.a(vo9Var == vo9.b ? 0 : 1);
                    }
                    rn9Var.E0 = a;
                    rn9Var.C0 = ((Math.max(jq7.n3, Math.min(jq7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    rn9Var.D0 = (r2 - r3) * 1000000;
                    rn9Var.s.b("synthetic camera switch started: from=" + vo9Var + ", to=" + vo9Var2 + ", expectedWaitMs=" + rn9Var.E0 + ", targetBlurRadiusPx=" + (((rn9Var.X.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((rn9Var.C0 + rn9Var.D0) / 1000000));
                    rn9Var.t0 = -1L;
                    handler.removeCallbacks(rn9Var.d1);
                    handler.post(rn9Var.d1);
                    return;
                }
                return;
            case 13:
                ht9 ht9Var = (ht9) this.b;
                dt9 dt9Var = ht9Var.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                bvb bvbVar4 = (bvb) this.d;
                ArrayList arrayList5 = ht9Var.i;
                ?? r6 = ht9Var.c;
                int i8 = ht9Var.a;
                boolean z8 = ht9Var.b;
                if (tLObject5 instanceof qod) {
                    ht9Var.e = true;
                    qod qodVar = (qod) tLObject5;
                    rd7.w1(i8).o4(qodVar.users, false);
                    rd7.w1(i8).h4(qodVar.chats, false);
                    hg7.c0(i8).s1(qodVar.users, qodVar.chats, true, true);
                    hg7.c0(i8).p1(qodVar.messages, false, true, false, 0, false, 3, 0L);
                    int i9 = 0;
                    while (i9 < qodVar.dialogs.size()) {
                        gt9 b3 = gt9.b(i8, qodVar.dialogs.get(i9), qodVar.messages);
                        ?? r11 = r9;
                        while (true) {
                            if (r11 < r6.size()) {
                                z2 = z8;
                                if (((gt9) r6.get(r11)).a == b3.a) {
                                    b3.e = ((gt9) r6.get(r11)).e;
                                    ((gt9) r6.get(r11)).b = b3.b;
                                } else {
                                    z8 = z2;
                                    r11++;
                                }
                            } else {
                                z2 = z8;
                            }
                        }
                        while (true) {
                            if (i3 < arrayList5.size()) {
                                i3 = ((gt9) arrayList5.get(i3)).a != b3.a ? i3 + 1 : 0;
                            } else {
                                arrayList5.add(b3);
                                if (b3.d()) {
                                    ht9Var.h++;
                                }
                            }
                        }
                        i9++;
                        z8 = z2;
                        r9 = false;
                    }
                    z = z8;
                    ht9Var.f = true;
                    ht9Var.g = qodVar.dialogs.size();
                    ht9Var.l();
                    pm.r(dt9Var);
                    pm.i3(dt9Var, 450L);
                    ht9Var.b = false;
                } else {
                    z = z8;
                    if (tLObject5 instanceof sod) {
                        ht9Var.e = true;
                        sod sodVar = (sod) tLObject5;
                        rd7.w1(i8).o4(sodVar.users, false);
                        rd7.w1(i8).h4(sodVar.chats, false);
                        hg7.c0(i8).s1(sodVar.users, sodVar.chats, true, true);
                        hg7.c0(i8).p1(sodVar.messages, false, true, false, 0, false, 3, 0L);
                        for (int i10 = 0; i10 < sodVar.dialogs.size(); i10++) {
                            gt9 b4 = gt9.b(i8, sodVar.dialogs.get(i10), sodVar.messages);
                            int i11 = 0;
                            while (true) {
                                if (i11 < r6.size()) {
                                    if (((gt9) r6.get(i11)).a == b4.a) {
                                        b4.e = ((gt9) r6.get(i11)).e;
                                        ((gt9) r6.get(i11)).b = b4.b;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                            while (true) {
                                if (i2 < arrayList5.size()) {
                                    i2 = ((gt9) arrayList5.get(i2)).a != b4.a ? i2 + 1 : 0;
                                } else {
                                    arrayList5.add(b4);
                                    if (b4.d()) {
                                        ht9Var.h++;
                                    }
                                }
                            }
                        }
                        ht9Var.g = sodVar.count;
                        ArrayList arrayList6 = ht9Var.j;
                        int i12 = 0;
                        for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                            if (((gt9) arrayList6.get(i13)).b) {
                                i12++;
                            }
                        }
                        if (arrayList5.size() + i12 < ht9Var.g && sodVar.dialogs.size() != 0) {
                            z5 = false;
                        }
                        ht9Var.f = z5;
                        ht9Var.l();
                        pm.r(dt9Var);
                        pm.i3(dt9Var, 450L);
                        ht9Var.b = false;
                    } else if (tLObject5 instanceof rod) {
                        ht9Var.e = true;
                        arrayList5.addAll(arrayList4);
                        ht9Var.g = ((rod) tLObject5).count;
                        ht9Var.h = 0;
                        for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                            if (((gt9) arrayList4.get(i14)).d()) {
                                ht9Var.h++;
                            }
                        }
                        boolean z9 = ht9Var.f;
                        boolean z10 = arrayList5.size() >= ht9Var.g;
                        ht9Var.f = z10;
                        ht9Var.b = false;
                        if (z10 && !z9) {
                            ht9Var.l();
                        }
                    } else if (bvbVar4 != null) {
                        ht9Var.e = true;
                        if ("SAVED_DIALOGS_UNSUPPORTED".equals(bvbVar4.text)) {
                            ht9Var.b = true;
                        }
                    }
                }
                if (ht9Var.b != z) {
                    rd7.w1(i8).d4.edit().putBoolean("savedMessagesUnsupported", ht9Var.b).apply();
                }
                ht9Var.d = false;
                return;
            case 14:
                uw9 uw9Var = (uw9) this.b;
                dk3 dk3Var = (dk3) this.c;
                Activity activity2 = (Activity) this.d;
                uv5 uv5Var = (uv5) this.e;
                dk3Var.showDialog(new pf5(activity2, dk3Var.getResourceProvider(), new hf9(uw9Var, dk3Var, (byte) 26)));
                uv5Var.v();
                return;
            case 15:
                uw9 uw9Var2 = (uw9) this.b;
                dk3 dk3Var2 = (dk3) this.c;
                bwc bwcVar = (bwc) this.d;
                uv5 uv5Var2 = (uv5) this.e;
                byte[] bArr = bwcVar.random_id;
                ave resourceProvider = dk3Var2.getResourceProvider();
                hf9 hf9Var = new hf9(uw9Var2, bwcVar, (byte) 25);
                int i15 = ic9.u1;
                int currentAccount = dk3Var2.getCurrentAccount();
                Activity parentActivity = dk3Var2.getParentActivity();
                if (parentActivity != null) {
                    fee feeVar = new fee();
                    feeVar.random_id = bArr;
                    feeVar.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(feeVar, new bv(parentActivity, resourceProvider, bArr, dk3Var2, hf9Var, currentAccount));
                }
                uv5Var2.v();
                return;
            case 16:
                u6a u6aVar = (u6a) this.b;
                k6a k6aVar = (k6a) this.c;
                File file2 = (File) this.d;
                n57 n57Var = (n57) this.e;
                dsb I0 = k6aVar.m.I0();
                if (I0.thumbs.isEmpty() || (I0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = uo5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            I0.thumbs.clear();
                            I0.thumbs.add(uo5.W(H2, 90.0f, 90.0f, 55, k6aVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        I0.thumbs.clear();
                        xc4.g(e3, true);
                    }
                }
                pm.h3(new wf7(u6aVar, k6aVar, file2, I0, n57Var, (byte) 26));
                return;
            case 17:
                u6a u6aVar2 = (u6a) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                k6a k6aVar2 = (k6a) this.d;
                String str7 = (String) this.e;
                if (tLObject6 != null) {
                    jpd jpdVar = (jpd) tLObject6;
                    ut6 mediaDataController = u6aVar2.getMediaDataController();
                    mediaDataController.getClass();
                    uzc uzcVar = jpdVar.set;
                    if (uzcVar != null) {
                        mediaDataController.M.k(uzcVar.id, jpdVar);
                        String str8 = jpdVar.set.short_name;
                        if (str8 != null) {
                            mediaDataController.R.put(str8.toLowerCase(), jpdVar);
                        }
                    }
                    osb osbVar = (osb) k6aVar2.h;
                    m5c m5cVar = new m5c();
                    osbVar.stickerset = m5cVar;
                    m5cVar.short_name = jpdVar.set.short_name;
                } else {
                    z4 = false;
                }
                ArrayList arrayList7 = (ArrayList) u6aVar2.a.remove(str7);
                if (arrayList7 == null || arrayList7.isEmpty()) {
                    return;
                }
                if (z4) {
                    u6aVar2.getMessagesStorage().x1(((k6a) arrayList7.get(0)).m.k, null, null, false);
                }
                jx9 secretChatHelper = u6aVar2.getSecretChatHelper();
                xpb xpbVar = (xpb) k6aVar2.d;
                n57 n57Var2 = k6aVar2.m;
                secretChatHelper.j(xpbVar, n57Var2.k, k6aVar2.n, null, null, n57Var2);
                return;
            case 18:
                m6a m6aVar = (m6a) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                ade adeVar = (ade) this.e;
                bvb bvbVar5 = (bvb) this.d;
                boolean z11 = tLObject7 instanceof nnd;
                n6a n6aVar = (n6a) m6aVar.b;
                u6a u6aVar3 = n6aVar.q;
                if (!z11) {
                    u6aVar3.H.l(n6aVar.j);
                    u6aVar3.getNotificationCenter().k(jq7.x1, Long.valueOf(n6aVar.j), adeVar, bvbVar5);
                    return;
                }
                n6aVar.k = ((nnd) tLObject7).id;
                ArrayList arrayList8 = n6aVar.f;
                HashSet hashSet = n6aVar.c;
                hashSet.remove(n6aVar.a);
                u6aVar3.getNotificationCenter().k(jq7.x1, Long.valueOf(n6aVar.j));
                if (hashSet.isEmpty()) {
                    vfe vfeVar = new vfe();
                    vfeVar.peer = n6aVar.g;
                    vfeVar.import_id = n6aVar.k;
                    u6aVar3.getConnectionsManager().sendRequest(vfeVar, new m6a(n6aVar, vfeVar, b));
                }
                n6aVar.n = SystemClock.elapsedRealtime();
                int size = arrayList8.size();
                for (int i16 = 0; i16 < size; i16++) {
                    u6aVar3.getFileLoader().k0(false, 67108864, (String) arrayList8.get(i16), true);
                }
                return;
            case 19:
                m6a m6aVar2 = (m6a) this.b;
                bvb bvbVar6 = (bvb) this.d;
                zle zleVar = (zle) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                p6a p6aVar = (p6a) m6aVar2.b;
                u6a u6aVar4 = p6aVar.o;
                u6aVar4.J.remove(p6aVar.e);
                if (bvbVar6 == null) {
                    u6aVar4.getNotificationCenter().k(jq7.y1, p6aVar.e);
                } else {
                    u6aVar4.getNotificationCenter().k(jq7.y1, p6aVar.e, zleVar, bvbVar6);
                }
                if (tLObject8 instanceof jpd) {
                    if (u6aVar4.getNotificationCenter().a.indexOfKey(jq7.z1) >= 0) {
                        u6aVar4.getNotificationCenter().k(jq7.z1, tLObject8);
                        return;
                    } else {
                        u6aVar4.getMediaDataController().j2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                bf bfVar2 = (bf) this.c;
                bvb bvbVar7 = (bvb) this.d;
                rcd rcdVar = (rcd) this.e;
                sessionsActivity.getClass();
                try {
                    bfVar2.dismiss();
                } catch (Exception e4) {
                    xc4.g(e4, true);
                }
                if (bvbVar7 == null) {
                    sessionsActivity.d.remove(rcdVar);
                    sessionsActivity.z0();
                    aaa aaaVar = sessionsActivity.a;
                    if (aaaVar != null) {
                        aaaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                bf bfVar3 = (bf) this.c;
                bvb bvbVar8 = (bvb) this.d;
                qfb qfbVar = (qfb) this.e;
                sessionsActivity2.getClass();
                try {
                    bfVar3.dismiss();
                } catch (Exception e5) {
                    xc4.g(e5, true);
                }
                if (bvbVar8 == null) {
                    sessionsActivity2.d.remove(qfbVar);
                    sessionsActivity2.e.remove(qfbVar);
                    sessionsActivity2.z0();
                    aaa aaaVar2 = sessionsActivity2.a;
                    if (aaaVar2 != null) {
                        aaaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                lu6 lu6Var = (lu6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                bvb bvbVar9 = (bvb) this.d;
                za1 za1Var = (za1) this.e;
                lu6Var.b = tLObject9;
                lu6Var.c = bvbVar9;
                za1Var.run();
                return;
            case 23:
                ((xaa) this.b).k0((bvb) this.d, (TLObject) this.c, (String) this.e);
                return;
            case 24:
                TLObject tLObject10 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                av0 av0Var = (av0) this.d;
                x8d x8dVar = (x8d) this.e;
                if (!dja.b(xfb.b, tLObject10)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    av0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                x8dVar.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                av0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                lda ldaVar = (lda) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                uca ucaVar = (uca) this.d;
                krb krbVar = (krb) this.e;
                atomicReference.set(null);
                ucaVar.didReceivedNotification(jq7.z5, ldaVar.a, Long.valueOf(-krbVar.id));
                return;
            case 26:
                lja ljaVar = (lja) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                bvb bvbVar10 = (bvb) this.d;
                v4c v4cVar = (v4c) this.e;
                ljaVar.y = false;
                int currentTime = ljaVar.getConnectionsManager().getCurrentTime();
                if (tLObject11 instanceof k8d) {
                    ljaVar.w = 0;
                    ljaVar.h = currentTime;
                    ljaVar.S = "ok";
                    ljaVar.b((k8d) tLObject11, "report");
                    if (ljaVar.c != null && ljaVar.c.restricted) {
                        ljaVar.S = "restricted";
                    }
                    r9 = true;
                } else {
                    if (bvbVar10 != null) {
                        ljaVar.v("report error " + bvbVar10.text);
                        String h = nja.h(bvbVar10);
                        if (h != null) {
                            ljaVar.S = h;
                        }
                        String str9 = bvbVar10.text;
                        if (str9 == null || !str9.startsWith("FLOOD_WAIT_")) {
                            int i17 = bvbVar10.code;
                            if (i17 != 400 && i17 != 403 && !"SIM_BIND_NOT_IN_SCOPE".equals(bvbVar10.text) && !"SIM_BIND_MOBILE_REQUIRED".equals(bvbVar10.text)) {
                                ljaVar.w = currentTime + 60;
                            }
                        } else {
                            ljaVar.s = Math.max(60, Utilities.A(bvbVar10.text).intValue()) + currentTime;
                        }
                    }
                    z3 = false;
                }
                if (z3) {
                    ljaVar.f.remove(v4cVar);
                }
                ljaVar.D();
                xjf xjfVar3 = ljaVar.L;
                if (xjfVar3 != null && ljaVar.K == v4cVar.seq) {
                    ljaVar.L = null;
                    ljaVar.K = 0L;
                    xjfVar3.a(Boolean.valueOf(r9));
                }
                if (z3) {
                    ljaVar.m();
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                lja ljaVar2 = (lja) this.b;
                String str10 = (String) this.c;
                v4c v4cVar2 = (v4c) this.d;
                tg9 tg9Var = (tg9) this.e;
                bwd bwdVar = new bwd();
                bwdVar.nonce = str10;
                bwdVar.status = v4cVar2;
                ljaVar2.getConnectionsManager().sendRequest(bwdVar, new uf2((Object) ljaVar2, (Object) v4cVar2, (Object) tg9Var, false, (Object) str10, (byte) 5), 2);
                return;
            default:
                bta btaVar = (bta) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                ewc ewcVar = (ewc) this.d;
                a61[] a61VarArr = (a61[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                cwc r1 = btaVar.r1();
                xw4.c(btaVar.a).j(r1.gift_id, new jv0(btaVar, r1, ewcVar, a61VarArr, zArr3, (byte) 8));
                return;
        }
    }

    public /* synthetic */ mr8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ mr8(Object obj, TLObject tLObject, Object obj2, bvb bvbVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = bvbVar;
    }

    public /* synthetic */ mr8(TLObject tLObject, boolean[] zArr, av0 av0Var, x8d x8dVar) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = av0Var;
        this.e = x8dVar;
    }

    public /* synthetic */ mr8(e eVar, bvb bvbVar, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = bvbVar;
        this.c = tLObject;
        this.e = str;
    }
}
