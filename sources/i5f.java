// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class i5f {
    public static uxd a(gjb gjbVar) {
        prd prdVar = (prd) vj7.c().a(prd.class);
        exe exeVar = (exe) prdVar.a.c(gjbVar);
        Executor executor = (Executor) prdVar.b.a.get();
        zof b = hpf.b();
        uxd uxdVar = new uxd(exeVar, executor);
        ef4 ef4Var = new ef4();
        ef4Var.c = dff.b;
        whb whbVar = new whb((byte) 20, false);
        whbVar.c = gjbVar.a();
        whbVar.b = uff.b;
        ef4Var.d = new flf(whbVar);
        nsb.c(1, new rd1(b, new px(ef4Var, 1), xff.O4, b.c(), (byte) 5));
        return uxdVar;
    }
}
