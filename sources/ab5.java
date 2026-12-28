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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ab5 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ab5(db5 db5Var, String str, oa5 oa5Var, long j, long j2, d8f d8fVar) {
        this.e = db5Var;
        this.f = str;
        this.h = oa5Var;
        this.c = j;
        this.d = j2;
        this.b = d8fVar;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [db5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [oa5] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        LinkedHashMap linkedHashMap;
        oa5 oa5Var;
        Iterator it;
        Iterator it2;
        cb5 s;
        String str = null;
        switch (this.a) {
            case 0:
                ?? r2 = (db5) this.e;
                String str2 = (String) this.f;
                oa5 oa5Var2 = (oa5) this.h;
                long j = this.c;
                long j2 = this.d;
                d8f d8fVar = this.b;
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
                            oa5Var = linkedHashMap2;
                            linkedHashMap = r10;
                            if (oa5Var != null) {
                                oa5Var.close();
                            }
                            it = linkedHashMap.values().iterator();
                            while (it.hasNext()) {
                                ((oa5) it.next()).close();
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
                        str = !(e instanceof bb5) ? e.getMessage() : "STORAGE_BROKEN";
                        if (linkedHashMap2 != 0) {
                            linkedHashMap2.close();
                        }
                        it2 = r10.values().iterator();
                        while (it2.hasNext()) {
                            ((oa5) it2.next()).close();
                        }
                        r2.e(arrayList);
                        nm.h3(new kg7((Object) r2, (Object) d8fVar, j, (Object) str, (byte) 9));
                        return;
                    }
                    if (str2.isEmpty() || oa5Var2 == null || oa5Var2.e()) {
                        throw new bb5("INVALID_ARGUMENT");
                    }
                    Object obj = db5.g;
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
                                throw new bb5("USER_MISMATCH");
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            linkedHashMap = linkedHashMap2;
                            oa5Var = oa5Var2;
                            if (oa5Var != null) {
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
                        ((LinkedHashMap) s.e).put(str2, r2.j(s, str2, oa5Var2, arrayList, j));
                        r10.put(str2, oa5Var2);
                        s.a = ConnectionsManager.getInstance(r2.b).getCurrentTime();
                        synchronized (obj) {
                            r2.c(j);
                            r2.w(s, r10);
                            r2.d(s);
                        }
                        oa5Var2.close();
                        Iterator it3 = r10.values().iterator();
                        while (it3.hasNext()) {
                            ((oa5) it3.next()).close();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        linkedHashMap2 = oa5Var2;
                        r2.m(e);
                        str = !(e instanceof bb5) ? e.getMessage() : "STORAGE_BROKEN";
                        if (linkedHashMap2 != 0) {
                        }
                        it2 = r10.values().iterator();
                        while (it2.hasNext()) {
                        }
                        r2.e(arrayList);
                        nm.h3(new kg7((Object) r2, (Object) d8fVar, j, (Object) str, (byte) 9));
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        linkedHashMap2 = oa5Var2;
                        th = th;
                        oa5Var = linkedHashMap2;
                        linkedHashMap = r10;
                        if (oa5Var != null) {
                        }
                        it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                        }
                        r2.e(arrayList);
                        throw th;
                    }
                    r2.e(arrayList);
                    nm.h3(new kg7((Object) r2, (Object) d8fVar, j, (Object) str, (byte) 9));
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    r10 = linkedHashMap2;
                }
            default:
                c3b c3bVar = (c3b) this.e;
                d8f d8fVar2 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                TLObject tLObject = (TLObject) this.h;
                long j3 = this.c;
                long j4 = this.d;
                d8fVar2.a(tL_error);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!(tLObject instanceof ezc)) {
                        u41.b0(T).g0(tL_error, false);
                    } else if (j3 < 0 || j4 < 0) {
                        n41 I = u41.b0(T).I(R.raw.forward, ki6.M0(2131749763, null), nm.X2(ki6.a0(null, null, 2131749764, c3bVar.r1(), fj3.s(j3))));
                        I.u = true;
                        I.j();
                    } else {
                        yv1 ra = yv1.ra(j3);
                        ra.whenFullyVisible(new q0b(c3bVar, ra, j3, (byte) 0));
                        T.presentFragment(ra);
                    }
                }
                o5b.v(c3bVar.a, false).M(j3);
                o5b.v(c3bVar.a, false).M(j4);
                return;
        }
    }

    public /* synthetic */ ab5(c3b c3bVar, d8f d8fVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = c3bVar;
        this.b = d8fVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
