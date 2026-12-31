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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pu8(yaa yaaVar, jxb jxbVar, rle rleVar, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = yaaVar;
        this.d = jxbVar;
        this.e = rleVar;
        this.c = tLObject;
    }

    private final void a() {
        l6c l6cVar;
        hoa hoaVar = (hoa) this.b;
        TLObject tLObject = (TLObject) this.c;
        jxb jxbVar = (jxb) this.d;
        pk9 pk9Var = (pk9) this.e;
        String str = "fallback";
        if (!(tLObject instanceof gfd)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            sb.append(jxbVar != null ? jxbVar.text : null);
            hoaVar.v(sb.toString());
            if (jxbVar != null && !"SIM_BIND_UNAVAILABLE".equals(jxbVar.text)) {
                str = jxbVar.text;
            }
            pk9Var.a(str);
            return;
        }
        String str2 = ((gfd) tLObject).nonce;
        t41 m = v4.m(hoaVar.d, a.b, hoaVar.a());
        if (!m.b && (l6cVar = (l6c) m.c) != null && l6cVar.status == bwc.a && !l6cVar.ambiguous) {
            if (((l6cVar == null || (l6cVar.flags & 2) == 0) ? -1 : l6cVar.matched_subscription_id) > 0) {
                l6cVar.trigger = hoaVar.a ? "recovery" : "bind";
                l6cVar.seq = hoaVar.w();
                l6cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                l6cVar.fresh = true;
                wvd wvdVar = new wvd();
                wvdVar.nonce = str2;
                wvdVar.status = l6cVar;
                hoaVar.getConnectionsManager().sendRequest(wvdVar, new pg2((Object) hoaVar, (Object) l6cVar, (Object) pk9Var, true, (Object) str2, (byte) 5), 2);
                return;
            }
        }
        hoaVar.v("native: no match on the live check");
        pk9Var.a("fallback");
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
                jxb jxbVar = (jxb) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF = ProfileActivity.o7;
                if (loa.d(flb.b, tLObject)) {
                    i = 0;
                } else {
                    profileActivity.getClass();
                    i = 0;
                    j41.b0(profileActivity).f0(jxbVar, false);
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
                    paf.R0(profileActivity2.getParentActivity(), profileActivity2, strArr[0], str2, str3, new u12(profileActivity2, (byte) 7), null);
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
                        Toast.makeText(activity, rf6.M0(2131751028, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + rf6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                jxb jxbVar2 = (jxb) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                String str4 = (String) this.e;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity3.X2(jxbVar2, tLObject2, str4);
                return;
            case 4:
                fw8 fw8Var = (fw8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                zhf zhfVar = (zhf) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity4 = fw8Var.b;
                profileActivity4.r0.g1--;
                if (tLObject3 instanceof jsd) {
                    jsd jsdVar = (jsd) tLObject3;
                    profileActivity4.getMessagesController().o4(jsdVar.users, false);
                    s8d b2 = profileActivity4.getMessagesController().b2(Long.valueOf(zhfVar.n));
                    TLRPC.Photo photo2 = jsdVar.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity4.r0.Z0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (b2 != null) {
                            b2.photo.photo_id = jsdVar.photo.id;
                            zhfVar.v(b2);
                            zhfVar.u(true);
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
                sad sadVar = (sad) this.e;
                jxb jxbVar3 = (jxb) this.d;
                ProfileActivity profileActivity5 = ((ww8) cmVar.d).e;
                profileActivity5.T3(null);
                if (!(tLObject4 instanceof gjd)) {
                    j41.c0(jxbVar3);
                    return;
                }
                TLObject b22 = profileActivity5.h1 != 0 ? profileActivity5.getMessagesController().b2(Long.valueOf(profileActivity5.h1)) : profileActivity5.getMessagesController().O0(Long.valueOf(profileActivity5.i1));
                if (profileActivity5.getParentActivity() != null) {
                    ong.a(profileActivity5.getParentActivity(), 0, sadVar.username, b22, (gjd) tLObject4, profileActivity5.D0);
                    return;
                }
                return;
            case 6:
                final cz8 cz8Var = (cz8) this.b;
                etc etcVar = (etc) this.c;
                x15 x15Var = (x15) this.d;
                final View view = (View) this.e;
                sja sjaVar = cz8Var.a;
                if (etcVar.unsaved) {
                    etcVar.unsaved = false;
                    x15Var.i(etcVar, true, false);
                    tie tieVar = new tie();
                    tieVar.stargift = cz8Var.e.h(etcVar);
                    tieVar.unsave = etcVar.unsaved;
                    ConnectionsManager.getInstance(cz8Var.b).sendRequest(tieVar, null, 64);
                }
                boolean z6 = etcVar.pinned_to_top;
                final boolean z7 = !z6;
                if (cz8Var.e.r(etcVar, z7, false)) {
                    new ez8(cz8Var.getContext(), sjaVar.c, etcVar, cz8Var.c, new qjf() { // from class: wy8
                        @Override // qjf
                        public final Object run() {
                            ((x15) view).d(z7, true);
                            cz8 cz8Var2 = cz8.this;
                            cz8Var2.f.B0(0);
                            return j41.b0(cz8Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z6) {
                    os2.v(null, 2131749746, j41.b0(sjaVar.a), R.raw.ic_unpin, 36);
                } else {
                    j41.b0(sjaVar.a).I(R.raw.ic_pin, rf6.M0(2131749953, null), rf6.M0(2131749954, null)).j();
                }
                ((x15) view).d(z7, true);
                cz8Var.f.B0(0);
                return;
            case 7:
                mgf mgfVar = (mgf) this.b;
                l49 l49Var = (l49) this.c;
                zjf zjfVar = (zjf) this.d;
                yjf yjfVar = (yjf) this.e;
                if (l49.d(mgfVar.getParentActivity())) {
                    l49Var.e();
                    ad8 ad8Var = new ad8(10, false, false, null);
                    ad8Var.M = (byte) 1;
                    ad8Var.N = false;
                    ad8Var.I = false;
                    ad8Var.b0 = new c27(zjfVar, mgfVar, yjfVar, false, (byte) 9);
                    mgfVar.presentFragment(ad8Var);
                    return;
                }
                return;
            case 8:
                String str5 = (String) this.b;
                zjf zjfVar2 = (zjf) this.c;
                e eVar = (e) this.d;
                yjf yjfVar2 = (yjf) this.e;
                try {
                    Point f1 = pm.f1();
                    Bitmap H = sq5.H(str5, null, f1.x, f1.y, true);
                    if (H != null) {
                        str = l49.l(H, zjfVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
                pm.h3(new i49(eVar, str, yjfVar2));
                return;
            case 9:
                c69 c69Var = (c69) this.b;
                wi7 wi7Var = (wi7) this.c;
                b69 b69Var = (b69) this.d;
                yee yeeVar = (yee) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        int i5 = 0;
                        sQLiteCursor = wi7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(b69Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(i5)));
                            i5 = 0;
                        }
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    pm.h3(new pu8((Object) c69Var, (Object) arrayList2, (Object) b69Var, (Object) yeeVar, (byte) 10));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 10:
                c69 c69Var2 = (c69) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                b69 b69Var2 = (b69) this.d;
                yee yeeVar2 = (yee) this.e;
                int i6 = c69Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < b69Var2.a()) {
                    nbe nbeVar = new nbe();
                    nbeVar.shortcut_id = b69Var2.a;
                    ConnectionsManager.getInstance(i6).sendRequest(nbeVar, new z78((Object) c69Var2, (Object) arrayList3, (Object) yeeVar2, (byte) 9));
                    return;
                } else {
                    yeeVar2.id = arrayList3;
                    for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                        yeeVar2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i6).sendRequest(yeeVar2, null);
                    return;
                }
            case 11:
                o66 o66Var = (o66) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str6 = (String) this.d;
                qe9 qe9Var = (qe9) this.e;
                if (o66Var != null && ((y66) o66Var).b.compareTo(n66.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str6, qe9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str6, new IllegalStateException("Lifecycle is not at least created when dispatching " + qe9Var));
                return;
            case 12:
                zr9 zr9Var = (zr9) this.b;
                et9 et9Var = (et9) this.c;
                et9 et9Var2 = (et9) this.d;
                Handler handler = (Handler) this.e;
                if (zr9Var.W0 && zr9Var.z0 == 0 && zr9Var.w0) {
                    zr9Var.X.g(zr9Var.V, zr9Var.N, false);
                    zr9Var.x0 = false;
                    zr9Var.y0 = false;
                    zr9Var.F0 = 0.0f;
                    zr9Var.z0 = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    zr9Var.A0 = elapsedRealtimeNanos;
                    zr9Var.B0 = elapsedRealtimeNanos;
                    zr9Var.N0 = zr9Var.O0;
                    zr9Var.O0 = false;
                    zr9Var.i2 = 0L;
                    zr9Var.h2 = 0L;
                    zr9Var.g2 = 0L;
                    zr9Var.f2 = 0L;
                    zr9Var.G0 = et9Var;
                    zr9Var.H0 = et9Var2;
                    String[] strArr2 = qt9.a;
                    synchronized (qt9.class) {
                        qt9.b();
                        if (et9Var == et9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = qt9.a(et9Var == et9.b ? 0 : 1);
                    }
                    zr9Var.E0 = a;
                    zr9Var.C0 = ((Math.max(ws7.n3, Math.min(ws7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    zr9Var.D0 = (r2 - r3) * 1000000;
                    zr9Var.s.b("synthetic camera switch started: from=" + et9Var + ", to=" + et9Var2 + ", expectedWaitMs=" + zr9Var.E0 + ", targetBlurRadiusPx=" + (((zr9Var.X.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((zr9Var.C0 + zr9Var.D0) / 1000000));
                    zr9Var.t0 = -1L;
                    handler.removeCallbacks(zr9Var.d1);
                    handler.post(zr9Var.d1);
                    return;
                }
                return;
            case 13:
                px9 px9Var = (px9) this.b;
                lx9 lx9Var = px9Var.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                jxb jxbVar4 = (jxb) this.d;
                ArrayList arrayList5 = px9Var.i;
                ?? r6 = px9Var.c;
                int i8 = px9Var.a;
                boolean z8 = px9Var.b;
                if (tLObject5 instanceof lod) {
                    px9Var.e = true;
                    lod lodVar = (lod) tLObject5;
                    gg7.w1(i8).o4(lodVar.users, false);
                    gg7.w1(i8).h4(lodVar.chats, false);
                    wi7.c0(i8).s1(lodVar.users, lodVar.chats, true, true);
                    wi7.c0(i8).p1(lodVar.messages, false, true, false, 0, false, 3, 0L);
                    int i9 = 0;
                    while (i9 < lodVar.dialogs.size()) {
                        ox9 b3 = ox9.b(i8, lodVar.dialogs.get(i9), lodVar.messages);
                        ?? r11 = r9;
                        while (true) {
                            if (r11 < r6.size()) {
                                z2 = z8;
                                if (((ox9) r6.get(r11)).a == b3.a) {
                                    b3.e = ((ox9) r6.get(r11)).e;
                                    ((ox9) r6.get(r11)).b = b3.b;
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
                                i3 = ((ox9) arrayList5.get(i3)).a != b3.a ? i3 + 1 : 0;
                            } else {
                                arrayList5.add(b3);
                                if (b3.d()) {
                                    px9Var.h++;
                                }
                            }
                        }
                        i9++;
                        z8 = z2;
                        r9 = false;
                    }
                    z = z8;
                    px9Var.f = true;
                    px9Var.g = lodVar.dialogs.size();
                    px9Var.l();
                    pm.r(lx9Var);
                    pm.i3(lx9Var, 450L);
                    px9Var.b = false;
                } else {
                    z = z8;
                    if (tLObject5 instanceof nod) {
                        px9Var.e = true;
                        nod nodVar = (nod) tLObject5;
                        gg7.w1(i8).o4(nodVar.users, false);
                        gg7.w1(i8).h4(nodVar.chats, false);
                        wi7.c0(i8).s1(nodVar.users, nodVar.chats, true, true);
                        wi7.c0(i8).p1(nodVar.messages, false, true, false, 0, false, 3, 0L);
                        for (int i10 = 0; i10 < nodVar.dialogs.size(); i10++) {
                            ox9 b4 = ox9.b(i8, nodVar.dialogs.get(i10), nodVar.messages);
                            int i11 = 0;
                            while (true) {
                                if (i11 < r6.size()) {
                                    if (((ox9) r6.get(i11)).a == b4.a) {
                                        b4.e = ((ox9) r6.get(i11)).e;
                                        ((ox9) r6.get(i11)).b = b4.b;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                            while (true) {
                                if (i2 < arrayList5.size()) {
                                    i2 = ((ox9) arrayList5.get(i2)).a != b4.a ? i2 + 1 : 0;
                                } else {
                                    arrayList5.add(b4);
                                    if (b4.d()) {
                                        px9Var.h++;
                                    }
                                }
                            }
                        }
                        px9Var.g = nodVar.count;
                        ArrayList arrayList6 = px9Var.j;
                        int i12 = 0;
                        for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                            if (((ox9) arrayList6.get(i13)).b) {
                                i12++;
                            }
                        }
                        if (arrayList5.size() + i12 < px9Var.g && nodVar.dialogs.size() != 0) {
                            z5 = false;
                        }
                        px9Var.f = z5;
                        px9Var.l();
                        pm.r(lx9Var);
                        pm.i3(lx9Var, 450L);
                        px9Var.b = false;
                    } else if (tLObject5 instanceof mod) {
                        px9Var.e = true;
                        arrayList5.addAll(arrayList4);
                        px9Var.g = ((mod) tLObject5).count;
                        px9Var.h = 0;
                        for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                            if (((ox9) arrayList4.get(i14)).d()) {
                                px9Var.h++;
                            }
                        }
                        boolean z9 = px9Var.f;
                        boolean z10 = arrayList5.size() >= px9Var.g;
                        px9Var.f = z10;
                        px9Var.b = false;
                        if (z10 && !z9) {
                            px9Var.l();
                        }
                    } else if (jxbVar4 != null) {
                        px9Var.e = true;
                        if ("SAVED_DIALOGS_UNSUPPORTED".equals(jxbVar4.text)) {
                            px9Var.b = true;
                        }
                    }
                }
                if (px9Var.b != z) {
                    gg7.w1(i8).d4.edit().putBoolean("savedMessagesUnsupported", px9Var.b).apply();
                }
                px9Var.d = false;
                return;
            case 14:
                e1a e1aVar = (e1a) this.b;
                jl3 jl3Var = (jl3) this.c;
                Activity activity2 = (Activity) this.d;
                wx5 wx5Var = (wx5) this.e;
                jl3Var.showDialog(new lh5(activity2, jl3Var.getResourceProvider(), new cj9(e1aVar, jl3Var, (byte) 26)));
                wx5Var.v();
                return;
            case 15:
                e1a e1aVar2 = (e1a) this.b;
                jl3 jl3Var2 = (jl3) this.c;
                ewc ewcVar = (ewc) this.d;
                wx5 wx5Var2 = (wx5) this.e;
                byte[] bArr = ewcVar.random_id;
                wue resourceProvider = jl3Var2.getResourceProvider();
                cj9 cj9Var = new cj9(e1aVar2, ewcVar, (byte) 25);
                int i15 = bg9.u1;
                int currentAccount = jl3Var2.getCurrentAccount();
                Activity parentActivity = jl3Var2.getParentActivity();
                if (parentActivity != null) {
                    zde zdeVar = new zde();
                    zdeVar.random_id = bArr;
                    zdeVar.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(zdeVar, new bv(parentActivity, resourceProvider, bArr, jl3Var2, cj9Var, currentAccount));
                }
                wx5Var2.v();
                return;
            case 16:
                hba hbaVar = (hba) this.b;
                waa waaVar = (waa) this.c;
                File file2 = (File) this.d;
                z77 z77Var = (z77) this.e;
                TLRPC.Document I0 = waaVar.m.I0();
                if (I0.thumbs.isEmpty() || (I0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = sq5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            I0.thumbs.clear();
                            I0.thumbs.add(sq5.V(H2, 90.0f, 90.0f, 55, waaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        I0.thumbs.clear();
                        qe4.g(e3, true);
                    }
                }
                pm.h3(new li7(hbaVar, waaVar, file2, I0, z77Var, (byte) 26));
                return;
            case 17:
                hba hbaVar2 = (hba) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                waa waaVar2 = (waa) this.d;
                String str7 = (String) this.e;
                if (tLObject6 != null) {
                    dpd dpdVar = (dpd) tLObject6;
                    cw6 mediaDataController = hbaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    rzc rzcVar = dpdVar.set;
                    if (rzcVar != null) {
                        mediaDataController.M.k(rzcVar.id, dpdVar);
                        String str8 = dpdVar.set.short_name;
                        if (str8 != null) {
                            mediaDataController.R.put(str8.toLowerCase(), dpdVar);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) waaVar2.h;
                    c7c c7cVar = new c7c();
                    tL_documentAttributeSticker_layer55.stickerset = c7cVar;
                    c7cVar.short_name = dpdVar.set.short_name;
                } else {
                    z4 = false;
                }
                ArrayList arrayList7 = (ArrayList) hbaVar2.a.remove(str7);
                if (arrayList7 == null || arrayList7.isEmpty()) {
                    return;
                }
                if (z4) {
                    hbaVar2.getMessagesStorage().x1(((waa) arrayList7.get(0)).m.k, null, null, false);
                }
                t1a secretChatHelper = hbaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) waaVar2.d;
                z77 z77Var2 = waaVar2.m;
                secretChatHelper.j(decryptedMessage, z77Var2.k, waaVar2.n, null, null, z77Var2);
                return;
            case 18:
                yaa yaaVar = (yaa) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                uce uceVar = (uce) this.e;
                jxb jxbVar5 = (jxb) this.d;
                boolean z11 = tLObject7 instanceof ind;
                zaa zaaVar = (zaa) yaaVar.b;
                hba hbaVar3 = zaaVar.q;
                if (!z11) {
                    hbaVar3.H.l(zaaVar.j);
                    hbaVar3.getNotificationCenter().k(ws7.x1, Long.valueOf(zaaVar.j), uceVar, jxbVar5);
                    return;
                }
                zaaVar.k = ((ind) tLObject7).id;
                ArrayList arrayList8 = zaaVar.f;
                HashSet hashSet = zaaVar.c;
                hashSet.remove(zaaVar.a);
                hbaVar3.getNotificationCenter().k(ws7.x1, Long.valueOf(zaaVar.j));
                if (hashSet.isEmpty()) {
                    nfe nfeVar = new nfe();
                    nfeVar.peer = zaaVar.g;
                    nfeVar.import_id = zaaVar.k;
                    hbaVar3.getConnectionsManager().sendRequest(nfeVar, new yaa(zaaVar, nfeVar, b));
                }
                zaaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList8.size();
                for (int i16 = 0; i16 < size; i16++) {
                    hbaVar3.getFileLoader().k0(false, 67108864, (String) arrayList8.get(i16), true);
                }
                return;
            case 19:
                yaa yaaVar2 = (yaa) this.b;
                jxb jxbVar6 = (jxb) this.d;
                rle rleVar = (rle) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                cba cbaVar = (cba) yaaVar2.b;
                hba hbaVar4 = cbaVar.o;
                hbaVar4.J.remove(cbaVar.e);
                if (jxbVar6 == null) {
                    hbaVar4.getNotificationCenter().k(ws7.y1, cbaVar.e);
                } else {
                    hbaVar4.getNotificationCenter().k(ws7.y1, cbaVar.e, rleVar, jxbVar6);
                }
                if (tLObject8 instanceof dpd) {
                    if (hbaVar4.getNotificationCenter().a.indexOfKey(ws7.z1) >= 0) {
                        hbaVar4.getNotificationCenter().k(ws7.z1, tLObject8);
                        return;
                    } else {
                        hbaVar4.getMediaDataController().j2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                bf bfVar2 = (bf) this.c;
                jxb jxbVar7 = (jxb) this.d;
                ncd ncdVar = (ncd) this.e;
                sessionsActivity.getClass();
                try {
                    bfVar2.dismiss();
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
                if (jxbVar7 == null) {
                    sessionsActivity.d.remove(ncdVar);
                    sessionsActivity.y0();
                    st stVar = sessionsActivity.a;
                    if (stVar != null) {
                        stVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                bf bfVar3 = (bf) this.c;
                jxb jxbVar8 = (jxb) this.d;
                ykb ykbVar = (ykb) this.e;
                sessionsActivity2.getClass();
                try {
                    bfVar3.dismiss();
                } catch (Exception e5) {
                    qe4.g(e5, true);
                }
                if (jxbVar8 == null) {
                    sessionsActivity2.d.remove(ykbVar);
                    sessionsActivity2.e.remove(ykbVar);
                    sessionsActivity2.y0();
                    st stVar2 = sessionsActivity2.a;
                    if (stVar2 != null) {
                        stVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                c27 c27Var = (c27) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                jxb jxbVar9 = (jxb) this.d;
                fb1 fb1Var = (fb1) this.e;
                c27Var.b = tLObject9;
                c27Var.c = jxbVar9;
                fb1Var.run();
                return;
            case 23:
                ((jfa) this.b).l0((jxb) this.d, (TLObject) this.c, (String) this.e);
                return;
            case 24:
                TLObject tLObject10 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                ev0 ev0Var = (ev0) this.d;
                t8d t8dVar = (t8d) this.e;
                if (!loa.d(flb.b, tLObject10)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    ev0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                t8dVar.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                ev0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                bia biaVar = (bia) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                kha khaVar = (kha) this.d;
                qub qubVar = (qub) this.e;
                atomicReference.set(null);
                khaVar.didReceivedNotification(ws7.z5, biaVar.a, Long.valueOf(-qubVar.id));
                return;
            case 26:
                hoa hoaVar = (hoa) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                jxb jxbVar10 = (jxb) this.d;
                l6c l6cVar = (l6c) this.e;
                hoaVar.y = false;
                int currentTime = hoaVar.getConnectionsManager().getCurrentTime();
                if (tLObject11 instanceof g8d) {
                    hoaVar.w = 0;
                    hoaVar.h = currentTime;
                    hoaVar.S = "ok";
                    hoaVar.b((g8d) tLObject11, "report");
                    if (hoaVar.c != null && hoaVar.c.restricted) {
                        hoaVar.S = "restricted";
                    }
                    r9 = true;
                } else {
                    if (jxbVar10 != null) {
                        hoaVar.v("report error " + jxbVar10.text);
                        String h = joa.h(jxbVar10);
                        if (h != null) {
                            hoaVar.S = h;
                        }
                        String str9 = jxbVar10.text;
                        if (str9 == null || !str9.startsWith("FLOOD_WAIT_")) {
                            int i17 = jxbVar10.code;
                            if (i17 != 400 && i17 != 403 && !"SIM_BIND_NOT_IN_SCOPE".equals(jxbVar10.text) && !"SIM_BIND_MOBILE_REQUIRED".equals(jxbVar10.text)) {
                                hoaVar.w = currentTime + 60;
                            }
                        } else {
                            hoaVar.s = Math.max(60, Utilities.A(jxbVar10.text).intValue()) + currentTime;
                        }
                    }
                    z3 = false;
                }
                if (z3) {
                    hoaVar.f.remove(l6cVar);
                }
                hoaVar.D();
                yjf yjfVar3 = hoaVar.L;
                if (yjfVar3 != null && hoaVar.K == l6cVar.seq) {
                    hoaVar.L = null;
                    hoaVar.K = 0L;
                    yjfVar3.a(Boolean.valueOf(r9));
                }
                if (z3) {
                    hoaVar.m();
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                hoa hoaVar2 = (hoa) this.b;
                String str10 = (String) this.c;
                l6c l6cVar2 = (l6c) this.d;
                pk9 pk9Var = (pk9) this.e;
                wvd wvdVar = new wvd();
                wvdVar.nonce = str10;
                wvdVar.status = l6cVar2;
                hoaVar2.getConnectionsManager().sendRequest(wvdVar, new pg2((Object) hoaVar2, (Object) l6cVar2, (Object) pk9Var, false, (Object) str10, (byte) 5), 2);
                return;
            default:
                zxa zxaVar = (zxa) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                hwc hwcVar = (hwc) this.d;
                g61[] g61VarArr = (g61[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                fwc r1 = zxaVar.r1();
                ry4.c(zxaVar.a).j(r1.gift_id, new nv0(zxaVar, r1, hwcVar, g61VarArr, zArr3, (byte) 8));
                return;
        }
    }

    public /* synthetic */ pu8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ pu8(Object obj, TLObject tLObject, Object obj2, jxb jxbVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = jxbVar;
    }

    public /* synthetic */ pu8(TLObject tLObject, boolean[] zArr, ev0 ev0Var, t8d t8dVar) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = ev0Var;
        this.e = t8dVar;
    }

    public /* synthetic */ pu8(e eVar, jxb jxbVar, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = jxbVar;
        this.c = tLObject;
        this.e = str;
    }
}
