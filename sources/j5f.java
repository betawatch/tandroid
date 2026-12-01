// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class j5f {
    public static vxd a(hjb hjbVar) {
        qrd qrdVar = (qrd) vj7.c().a(qrd.class);
        fxe fxeVar = (fxe) qrdVar.a.c(hjbVar);
        Executor executor = (Executor) qrdVar.b.a.get();
        apf b = ipf.b();
        vxd vxdVar = new vxd(fxeVar, executor);
        df4 df4Var = new df4();
        df4Var.c = eff.b;
        xhb xhbVar = new xhb((byte) 20, false);
        xhbVar.c = hjbVar.a();
        xhbVar.b = vff.b;
        df4Var.d = new glf(xhbVar);
        psb.c(1, new rd1(b, new px(df4Var, 1), yff.O4, b.c(), (byte) 5));
        return vxdVar;
    }
}
