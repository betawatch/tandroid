// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class i6f {
    public static vyd a(akb akbVar) {
        qsd qsdVar = (qsd) pk7.c().a(qsd.class);
        dye dyeVar = (dye) qsdVar.a.c(akbVar);
        Executor executor = (Executor) qsdVar.b.a.get();
        aqf b = iqf.b();
        vyd vydVar = new vyd(dyeVar, executor);
        zf4 zf4Var = new zf4();
        zf4Var.c = egf.b;
        jpb jpbVar = new jpb((byte) 18, false);
        jpbVar.c = akbVar.a();
        jpbVar.b = vgf.b;
        zf4Var.d = new gmf(jpbVar);
        utb.c(1, new de1(b, new dy(zf4Var, 1), ygf.O4, b.c(), (byte) 5));
        return vydVar;
    }
}
