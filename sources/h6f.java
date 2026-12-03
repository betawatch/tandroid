// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class h6f {
    public static uyd a(akb akbVar) {
        psd psdVar = (psd) pk7.c().a(psd.class);
        cye cyeVar = (cye) psdVar.a.c(akbVar);
        Executor executor = (Executor) psdVar.b.a.get();
        zpf b = hqf.b();
        uyd uydVar = new uyd(cyeVar, executor);
        ag4 ag4Var = new ag4();
        ag4Var.c = dgf.b;
        jpb jpbVar = new jpb((byte) 18, false);
        jpbVar.c = akbVar.a();
        jpbVar.b = ugf.b;
        ag4Var.d = new fmf(jpbVar);
        zzb.c(1, new ee1(b, new ey(ag4Var, 1), xgf.O4, b.c(), (byte) 5));
        return uydVar;
    }
}
