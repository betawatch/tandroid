// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class m65 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xjf b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ m65(p65 p65Var, String str, z55 z55Var, long j, long j2, xjf xjfVar) {
        this.e = p65Var;
        this.f = str;
        this.h = z55Var;
        this.c = j;
        this.d = j2;
        this.b = xjfVar;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, p65] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [z55] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        LinkedHashMap linkedHashMap;
        z55 z55Var;
        Iterator it;
        Iterator it2;
        o65 s;
        String str = null;
        switch (this.a) {
            case 0:
                ?? r2 = (p65) this.e;
                String str2 = (String) this.f;
                z55 z55Var2 = (z55) this.h;
                long j = this.c;
                long j2 = this.d;
                xjf xjfVar = this.b;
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
                            z55Var = linkedHashMap2;
                            linkedHashMap = r10;
                            if (z55Var != null) {
                                z55Var.close();
                            }
                            it = linkedHashMap.values().iterator();
                            while (it.hasNext()) {
                                ((z55) it.next()).close();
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
                        str = !(e instanceof n65) ? e.getMessage() : "STORAGE_BROKEN";
                        if (linkedHashMap2 != 0) {
                            linkedHashMap2.close();
                        }
                        it2 = r10.values().iterator();
                        while (it2.hasNext()) {
                            ((z55) it2.next()).close();
                        }
                        r2.e(arrayList);
                        pm.h3(new qa7((Object) r2, (Object) xjfVar, j, (Object) str, (byte) 9));
                        return;
                    }
                    if (str2.isEmpty() || z55Var2 == null || z55Var2.e()) {
                        throw new n65("INVALID_ARGUMENT");
                    }
                    Object obj = p65.g;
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
                                throw new n65("USER_MISMATCH");
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            linkedHashMap = linkedHashMap2;
                            z55Var = z55Var2;
                            if (z55Var != null) {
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
                        ((LinkedHashMap) s.e).put(str2, r2.j(s, str2, z55Var2, arrayList, j));
                        r10.put(str2, z55Var2);
                        s.a = ConnectionsManager.getInstance(r2.b).getCurrentTime();
                        synchronized (obj) {
                            r2.c(j);
                            r2.w(s, r10);
                            r2.d(s);
                        }
                        z55Var2.close();
                        Iterator it3 = r10.values().iterator();
                        while (it3.hasNext()) {
                            ((z55) it3.next()).close();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        linkedHashMap2 = z55Var2;
                        r2.m(e);
                        str = !(e instanceof n65) ? e.getMessage() : "STORAGE_BROKEN";
                        if (linkedHashMap2 != 0) {
                        }
                        it2 = r10.values().iterator();
                        while (it2.hasNext()) {
                        }
                        r2.e(arrayList);
                        pm.h3(new qa7((Object) r2, (Object) xjfVar, j, (Object) str, (byte) 9));
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        linkedHashMap2 = z55Var2;
                        th = th;
                        z55Var = linkedHashMap2;
                        linkedHashMap = r10;
                        if (z55Var != null) {
                        }
                        it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                        }
                        r2.e(arrayList);
                        throw th;
                    }
                    r2.e(arrayList);
                    pm.h3(new qa7((Object) r2, (Object) xjfVar, j, (Object) str, (byte) 9));
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    r10 = linkedHashMap2;
                }
            default:
                bta btaVar = (bta) this.e;
                xjf xjfVar2 = this.b;
                bvb bvbVar = (bvb) this.f;
                TLObject tLObject = (TLObject) this.h;
                long j3 = this.c;
                long j4 = this.d;
                xjfVar2.a(bvbVar);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!(tLObject instanceof k8d)) {
                        d41.b0(T).f0(bvbVar, false);
                    } else if (j3 < 0 || j4 < 0) {
                        w31 I = d41.b0(T).I(R.raw.forward, md6.M0(2131749763, null), pm.X2(md6.a0(null, null, 2131749764, btaVar.s1(), pth.s(j3))));
                        I.u = true;
                        I.j();
                    } else {
                        ku1 ra = ku1.ra(j3);
                        ra.whenFullyVisible(new wqa(btaVar, ra, j3, (byte) 0));
                        T.presentFragment(ra);
                    }
                }
                nva.v(btaVar.a, false).M(j3);
                nva.v(btaVar.a, false).M(j4);
                return;
        }
    }

    public /* synthetic */ m65(bta btaVar, xjf xjfVar, bvb bvbVar, TLObject tLObject, long j, long j2) {
        this.e = btaVar;
        this.b = xjfVar;
        this.f = bvbVar;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
