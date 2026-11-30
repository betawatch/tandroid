// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e45 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gfc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ e45(h45 h45Var, String str, z35 z35Var, long j, long j2, gfc gfcVar) {
        this.e = h45Var;
        this.f = str;
        this.h = z35Var;
        this.c = j;
        this.d = j2;
        this.b = gfcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0159 A[Catch: all -> 0x0190, TryCatch #0 {all -> 0x0190, blocks: (B:37:0x00f3, B:38:0x0109, B:52:0x0130, B:56:0x0152, B:58:0x0159, B:96:0x013b, B:99:0x013e, B:100:0x0147), top: B:18:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0174 A[LOOP:1: B:63:0x016e->B:65:0x0174, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a5 A[LOOP:2: B:74:0x019f->B:76:0x01a5, LOOP_END] */
    /* JADX WARN: Type inference failed for: r10v0, types: [long] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [h45, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [z35] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        LinkedHashMap linkedHashMap;
        z35 z35Var;
        Iterator it;
        Iterator it2;
        g45 s;
        String str = null;
        switch (this.a) {
            case 0:
                ?? r2 = (h45) this.e;
                String str2 = (String) this.f;
                z35 z35Var2 = (z35) this.h;
                long j = this.c;
                long j2 = this.d;
                gfc gfcVar = this.b;
                ?? r10 = j2;
                ArrayList arrayList = new ArrayList();
                ?? linkedHashMap2 = new LinkedHashMap();
                try {
                    try {
                        try {
                            r2.f = null;
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            z35Var = linkedHashMap2;
                            linkedHashMap = r10;
                            if (z35Var != null) {
                                z35Var.close();
                            }
                            it = linkedHashMap.values().iterator();
                            while (it.hasNext()) {
                                ((z35) it.next()).close();
                            }
                            r2.e(arrayList);
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                        r10 = linkedHashMap2;
                    }
                    try {
                    } catch (Exception e2) {
                        e = e2;
                        r2.m(e);
                        str = !(e instanceof f45) ? e.getMessage() : "STORAGE_BROKEN";
                        if (linkedHashMap2 != 0) {
                            linkedHashMap2.close();
                        }
                        it2 = r10.values().iterator();
                        while (it2.hasNext()) {
                            ((z35) it2.next()).close();
                        }
                        r2.e(arrayList);
                        gl.d3(new jb7((Object) r2, (Object) gfcVar, j, (Object) str, (byte) 9));
                        return;
                    }
                    if (str2.isEmpty() || z35Var2 == null || z35Var2.d()) {
                        throw new f45("INVALID_ARGUMENT");
                    }
                    Object obj = h45.g;
                    synchronized (obj) {
                        try {
                            r2.c(j);
                            s = r2.s();
                        } catch (Throwable th3) {
                            th = th3;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                        }
                    }
                    if (!((LinkedHashMap) s.e).isEmpty()) {
                        try {
                            if (s.d != r10) {
                                throw new f45("USER_MISMATCH");
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            linkedHashMap = linkedHashMap2;
                            z35Var = z35Var2;
                            if (z35Var != null) {
                            }
                            it = linkedHashMap.values().iterator();
                            while (it.hasNext()) {
                            }
                            r2.e(arrayList);
                            throw th;
                        }
                    }
                    s.d = r10;
                    r2.t(s, str2, linkedHashMap2, arrayList, j);
                    r10 = linkedHashMap2;
                    try {
                        ((LinkedHashMap) s.e).put(str2, r2.j(s, str2, z35Var2, arrayList, j));
                        r10.put(str2, z35Var2);
                        s.a = ConnectionsManager.getInstance(r2.b).getCurrentTime();
                        synchronized (obj) {
                            r2.c(j);
                            r2.w(s, r10);
                            r2.d(s);
                        }
                        z35Var2.close();
                        Iterator it3 = r10.values().iterator();
                        while (it3.hasNext()) {
                            ((z35) it3.next()).close();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        linkedHashMap2 = z35Var2;
                        r2.m(e);
                        str = !(e instanceof f45) ? e.getMessage() : "STORAGE_BROKEN";
                        if (linkedHashMap2 != 0) {
                        }
                        it2 = r10.values().iterator();
                        while (it2.hasNext()) {
                        }
                        r2.e(arrayList);
                        gl.d3(new jb7((Object) r2, (Object) gfcVar, j, (Object) str, (byte) 9));
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        linkedHashMap2 = z35Var2;
                        th = th;
                        z35Var = linkedHashMap2;
                        linkedHashMap = r10;
                        if (z35Var != null) {
                        }
                        it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                        }
                        r2.e(arrayList);
                        throw th;
                    }
                    r2.e(arrayList);
                    gl.d3(new jb7((Object) r2, (Object) gfcVar, j, (Object) str, (byte) 9));
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    r10 = linkedHashMap2;
                }
            default:
                kxa kxaVar = (kxa) this.e;
                gfc gfcVar2 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                TLObject tLObject = (TLObject) this.h;
                long j3 = this.c;
                long j4 = this.d;
                gfcVar2.a(tL_error);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!(tLObject instanceof TLRPC.Updates)) {
                        e31.b0(S).g0(tL_error, false);
                    } else if (j3 < 0 || j4 < 0) {
                        w21 I = e31.b0(S).I(R.raw.forward, sc6.M0(2131749835, null), gl.T2(sc6.a0(null, null, 2131749836, kxaVar.t1(), fg3.s(j3))));
                        I.u = true;
                        I.j();
                    } else {
                        cv1 ga = cv1.ga(j3);
                        ga.whenFullyVisible(new xua(kxaVar, ga, j3, (byte) 0));
                        S.presentFragment(ga);
                    }
                }
                wza.v(kxaVar.a, false).M(j3);
                wza.v(kxaVar.a, false).M(j4);
                return;
        }
    }

    public /* synthetic */ e45(kxa kxaVar, gfc gfcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = kxaVar;
        this.b = gfcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
