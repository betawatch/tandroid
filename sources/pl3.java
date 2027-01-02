// default package

import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class pl3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pl3(String str, Runnable[] runnableArr, int i, String str2, int i2) {
        this.a = (byte) 3;
        this.c = str;
        this.b = runnableArr;
        this.d = i;
        this.f = str2;
        this.e = i2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        switch (this.a) {
            case 0:
                uw9 uw9Var = (uw9) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                ree reeVar = (ree) this.f;
                ArrayList arrayList = new ArrayList();
                if (bvbVar == null) {
                    und undVar = (und) tLObject;
                    xj6 xj6Var = new xj6();
                    xj6 xj6Var2 = new xj6();
                    for (int i4 = 0; i4 < undVar.chats.size(); i4++) {
                        jlb jlbVar = undVar.chats.get(i4);
                        xj6Var.k(jlbVar.id, jlbVar);
                    }
                    for (int i5 = 0; i5 < undVar.users.size(); i5++) {
                        w8d w8dVar = undVar.users.get(i5);
                        xj6Var2.k(w8dVar.id, w8dVar);
                    }
                    int i6 = 0;
                    while (i6 < undVar.messages.size()) {
                        xj6 xj6Var3 = xj6Var;
                        n57 n57Var = new n57(uw9Var.w0, undVar.messages.get(i6), xj6Var2, xj6Var3, false, true);
                        arrayList.add(n57Var);
                        n57Var.a6(str, true);
                        i6++;
                        xj6Var = xj6Var3;
                    }
                }
                pm.h3(new ql3(uw9Var, i2, i3, bvbVar, str, tLObject, reeVar, arrayList, (byte) 1));
                return;
            case 1:
                boolean z = true;
                uw9 uw9Var2 = (uw9) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                uee ueeVar = (uee) this.f;
                int i9 = uw9Var2.w0;
                ArrayList arrayList2 = new ArrayList();
                if (bvbVar == null) {
                    und undVar2 = (und) tLObject;
                    xj6 xj6Var4 = new xj6();
                    xj6 xj6Var5 = new xj6();
                    int i10 = 0;
                    while (i10 < undVar2.chats.size()) {
                        jlb jlbVar2 = undVar2.chats.get(i10);
                        xj6Var4.k(jlbVar2.id, jlbVar2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < undVar2.users.size(); i11++) {
                        w8d w8dVar2 = undVar2.users.get(i11);
                        xj6Var5.k(w8dVar2.id, w8dVar2);
                    }
                    int i12 = 0;
                    while (i12 < undVar2.messages.size()) {
                        xj6 xj6Var6 = xj6Var4;
                        xj6 xj6Var7 = xj6Var5;
                        n57 n57Var2 = new n57(uw9Var2.w0, undVar2.messages.get(i12), xj6Var7, xj6Var6, false, true);
                        arrayList3.add(n57Var2);
                        n57Var2.a6(str2, z);
                        i12++;
                        xj6Var5 = xj6Var7;
                        xj6Var4 = xj6Var6;
                        z = true;
                    }
                    arrayList2 = arrayList3;
                }
                HashSet hashSet = new HashSet();
                if (bvbVar == null) {
                    und undVar3 = (und) tLObject;
                    int i13 = 0;
                    while (i13 < undVar3.messages.size()) {
                        a9c a9cVar = undVar3.messages.get(i13);
                        long E0 = n57.E0(a9cVar);
                        uee ueeVar2 = ueeVar;
                        if (((Integer) (a9cVar.out ? rd7.w1(i9).V : rd7.w1(i9).U).get(Long.valueOf(E0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(a9cVar.out), Long.valueOf(E0)));
                        }
                        i13++;
                        ueeVar = ueeVar2;
                    }
                }
                ql3 ql3Var = new ql3(uw9Var2, i7, i8, bvbVar, str2, tLObject, ueeVar, arrayList2, (byte) 0);
                if (hashSet.isEmpty()) {
                    pm.h3(ql3Var);
                    return;
                } else {
                    hg7.c0(i9).a.b(new qu2(uw9Var2, hashSet, ql3Var, (byte) 8));
                    return;
                }
            case 2:
                dc4 dc4Var = (dc4) this.b;
                cc4 cc4Var = (cc4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLMethod tLMethod = (TLMethod) this.f;
                if (cc4Var.l) {
                    xc4.d("received chunk but definitely cancelled offset=" + cc4Var.e + " size=" + cc4Var.c + " token=" + cc4Var.a);
                    return;
                }
                if (cc4Var.k) {
                    xc4.d("received cancelled chunk after cancelRequests! offset=" + cc4Var.e + " size=" + cc4Var.c + " token=" + cc4Var.a);
                }
                if (!dc4Var.D0.contains(cc4Var)) {
                    if (!dc4Var.E0.contains(cc4Var)) {
                        return;
                    }
                    int i16 = 0;
                    boolean z2 = false;
                    while (i16 < dc4Var.D0.size()) {
                        cc4 cc4Var2 = (cc4) dc4Var.D0.get(i16);
                        if (cc4Var2 != null && cc4Var2 != cc4Var && cc4Var2.e == cc4Var.e && cc4Var2.c == cc4Var.c) {
                            xc4.d("received cancelled chunk faster than new one! received=" + cc4Var.a + " new=" + cc4Var2.a);
                            ArrayList arrayList4 = dc4Var.D0;
                            if (z2) {
                                arrayList4.remove(i16);
                                i16--;
                            } else {
                                arrayList4.set(i16, cc4Var);
                                z2 = true;
                            }
                        }
                        i16++;
                    }
                }
                int i17 = 0;
                while (i17 < dc4Var.E0.size()) {
                    cc4 cc4Var3 = (cc4) dc4Var.E0.get(i17);
                    if (cc4Var3 != null && cc4Var3 != cc4Var && cc4Var3.e == cc4Var.e && cc4Var3.c == cc4Var.c) {
                        xc4.d("received new chunk faster than cancelled one! received=" + cc4Var.a + " cancelled=" + cc4Var3.a);
                        dc4Var.E0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (i21.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(dc4Var.I0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - cc4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(dc4Var.t0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    b50.q(cc4Var.a, sb);
                }
                if (cc4Var == dc4Var.e0) {
                    qm8.r(dc4Var.e0.e, new StringBuilder("frame get request completed "));
                    dc4Var.e0 = null;
                }
                if (bvbVar != null) {
                    Runnable runnable = cc4Var.m;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (bvbVar.code == -2000) {
                        dc4Var.D0.remove(cc4Var);
                        long j = dc4Var.P;
                        long j2 = cc4Var.c;
                        dc4Var.P = j - j2;
                        ArrayList arrayList5 = dc4Var.O;
                        long j3 = cc4Var.e;
                        dc4.o(j3, j2 + j3, arrayList5);
                        return;
                    }
                    if (!cc4Var.j && ud4.r(bvbVar.text)) {
                        dc4Var.p(cc4Var);
                        return;
                    } else if ((tLMethod instanceof mne) && bvbVar.text.equals("FILE_TOKEN_INVALID")) {
                        dc4Var.t0 = false;
                        dc4Var.e(cc4Var, false, false);
                        dc4Var.s(i15);
                        return;
                    }
                }
                if (tLObject instanceof kud) {
                    kud kudVar = (kud) tLObject;
                    if (!kudVar.file_hashes.isEmpty()) {
                        if (dc4Var.p0 == null) {
                            dc4Var.p0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < kudVar.file_hashes.size(); i18++) {
                            uvb uvbVar = kudVar.file_hashes.get(i18);
                            dc4Var.p0.put(Long.valueOf(uvbVar.offset), uvbVar);
                        }
                    }
                    if (dc4Var.y || (bArr = kudVar.encryption_iv) == null || (bArr2 = kudVar.encryption_key) == null || bArr.length != 16 || bArr2.length != 32) {
                        Runnable runnable2 = cc4Var.m;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                        bvb bvbVar2 = new bvb();
                        bvbVar2.text = "bad redirect response";
                        bvbVar2.code = 400;
                        dc4Var.n(cc4Var, bvbVar2);
                        return;
                    }
                    dc4Var.t0 = true;
                    dc4Var.x0 = kudVar.dc_id;
                    dc4Var.u0 = bArr;
                    dc4Var.v0 = bArr2;
                    dc4Var.w0 = kudVar.file_token;
                    dc4Var.e(cc4Var, false, false);
                    try {
                        dc4Var.b();
                        dc4Var.s(i15);
                        return;
                    } catch (IOException e) {
                        xc4.g(e, true);
                        dc4Var.j(0, false);
                        return;
                    }
                }
                if (tLObject instanceof hud) {
                    if (dc4Var.y0) {
                        return;
                    }
                    dc4Var.e(cc4Var, false, false);
                    dc4Var.y0 = true;
                    qne qneVar = new qne();
                    qneVar.file_token = dc4Var.w0;
                    qneVar.request_token = ((hud) tLObject).request_token;
                    ConnectionsManager.getInstance(dc4Var.Q).sendRequest(qneVar, new gc7((Object) dc4Var, i15, (Object) cc4Var, (byte) 6), null, null, 0, dc4Var.S, 1, true);
                    return;
                }
                if (tLObject instanceof jud) {
                    cc4Var.f = (jud) tLObject;
                } else if (tLObject instanceof lud) {
                    lud ludVar = (lud) tLObject;
                    cc4Var.g = ludVar;
                    if (dc4Var.a0 == 0 && (i = ludVar.size) != 0) {
                        dc4Var.a0 = i;
                    }
                } else {
                    cc4Var.h = (gud) tLObject;
                }
                if (tLObject != null) {
                    int i19 = dc4Var.Y0;
                    if (i19 == 50331648) {
                        vza.c(dc4Var.Q).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                    } else if (i19 == 33554432) {
                        vza.c(dc4Var.Q).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                    } else if (i19 == 16777216) {
                        vza.c(dc4Var.Q).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                    } else if (i19 == 67108864) {
                        String str3 = dc4Var.M0;
                        if (str3 == null || !(str3.toLowerCase().endsWith("mp3") || dc4Var.M0.toLowerCase().endsWith("m4a"))) {
                            vza.c(dc4Var.Q).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                        } else {
                            vza.c(dc4Var.Q).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                        }
                    }
                }
                if (bvbVar == null && tLObject != null) {
                    int objectSize = tLObject.getObjectSize();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j4 = dc4Var.d1;
                    if (j4 == 0 || elapsedRealtime - dc4Var.e1 > 2000) {
                        dc4Var.d1 = elapsedRealtime;
                        dc4Var.f1 = 0L;
                        dc4Var.g1 = 0;
                    } else {
                        long j5 = dc4Var.f1 + objectSize;
                        dc4Var.f1 = j5;
                        int i20 = dc4Var.g1 + 1;
                        dc4Var.g1 = i20;
                        if (i20 >= 2 && j5 >= 131072) {
                            long j6 = elapsedRealtime - j4;
                            if (j6 >= 500) {
                                long j7 = j5 << 3;
                                synchronized (gr3.class) {
                                    if (j7 > 0 && j6 > 0) {
                                        double d = (j7 * 1000.0d) / j6;
                                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                        long j8 = gr3.b;
                                        if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                            d = (d * 0.3d) + (gr3.a * 0.7d);
                                        }
                                        gr3.a = d;
                                        gr3.b = elapsedRealtime2;
                                    }
                                }
                                dc4Var.d1 = elapsedRealtime;
                                dc4Var.f1 = 0L;
                                dc4Var.g1 = 0;
                            }
                        }
                    }
                    dc4Var.e1 = elapsedRealtime;
                }
                dc4Var.n(cc4Var, bvbVar);
                Runnable runnable3 = cc4Var.m;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            default:
                pm.h3(new k01((String) this.c, (Runnable[]) this.b, this.d, (String) this.f, tLObject, this.e, (byte) 4));
                return;
        }
    }

    public /* synthetic */ pl3(Object obj, Object obj2, int i, int i2, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = i2;
        this.f = tLMethod;
    }
}
