// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
