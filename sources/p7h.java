// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class p7h {
    public static izf a(fyb fybVar) {
        etf etfVar = (etf) bu7.c().a(etf.class);
        pyg pygVar = (pyg) etfVar.a.c(fybVar);
        Executor executor = (Executor) etfVar.b.a.get();
        lqh b = tqh.b();
        izf izfVar = new izf(pygVar, executor);
        r1e r1eVar = new r1e((byte) 4);
        r1eVar.d = pgh.b;
        x5b x5bVar = new x5b((byte) 22, false);
        x5bVar.c = fybVar.a();
        x5bVar.b = ghh.b;
        r1eVar.e = new qmh(x5bVar);
        kuf.a(1, new cg1(b, new rz(r1eVar, 1), jhh.R4, b.c(), (byte) 5));
        return izfVar;
    }
}
