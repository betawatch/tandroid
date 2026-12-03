// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class h6f {
    public static uyd a(zjb zjbVar) {
        psd psdVar = (psd) ok7.c().a(psd.class);
        cye cyeVar = (cye) psdVar.a.c(zjbVar);
        Executor executor = (Executor) psdVar.b.a.get();
        zpf b = hqf.b();
        uyd uydVar = new uyd(cyeVar, executor);
        yf4 yf4Var = new yf4();
        yf4Var.c = dgf.b;
        ipb ipbVar = new ipb((byte) 18, false);
        ipbVar.c = zjbVar.a();
        ipbVar.b = ugf.b;
        yf4Var.d = new fmf(ipbVar);
        ttb.c(1, new de1(b, new dy(yf4Var, 1), xgf.O4, b.c(), (byte) 5));
        return uydVar;
    }
}
