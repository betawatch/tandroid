// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class b6h {
    public static txf a(zwb zwbVar) {
        prf prfVar = (prf) nt7.c().a(prf.class);
        axg axgVar = (axg) prfVar.a.c(zwbVar);
        Executor executor = (Executor) prfVar.b.a.get();
        woh b = eph.b();
        txf txfVar = new txf(axgVar, executor);
        f0e f0eVar = new f0e((byte) 4);
        f0eVar.d = afh.b;
        y4b y4bVar = new y4b((byte) 22, false);
        y4bVar.c = zwbVar.a();
        y4bVar.b = rfh.b;
        f0eVar.e = new blh(y4bVar);
        vsf.a(1, new bg1(b, new rz(f0eVar, 1), ufh.R4, b.c(), (byte) 5));
        return txfVar;
    }
}
