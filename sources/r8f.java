// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class r8f {
    public static a1e a(mmb mmbVar) {
        wud wudVar = (wud) zl7.c().a(wud.class);
        i0f i0fVar = (i0f) wudVar.a.c(mmbVar);
        Executor executor = (Executor) wudVar.b.a.get();
        fsf b = nsf.b();
        a1e a1eVar = new a1e(i0fVar, executor);
        qg4 qg4Var = new qg4();
        qg4Var.c = jif.b;
        sxa sxaVar = new sxa((byte) 21, false);
        sxaVar.c = mmbVar.a();
        sxaVar.b = ajf.b;
        qg4Var.d = new lof(sxaVar);
        gwb.c(1, new ne1(b, new ny(qg4Var, 1), djf.O4, b.c(), (byte) 5));
        return a1eVar;
    }
}
