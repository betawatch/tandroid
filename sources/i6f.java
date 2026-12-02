// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
