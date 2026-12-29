// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class q2i {
    public static ktg a(rob robVar) {
        gng gngVar = (gng) do7.c().a(gng.class);
        qsh qshVar = (qsh) gngVar.a.c(robVar);
        Executor executor = (Executor) gngVar.b.a.get();
        mki b = uki.b();
        ktg ktgVar = new ktg(qshVar, executor);
        sve sveVar = new sve((byte) 4);
        sveVar.d = qai.b;
        i2i i2iVar = new i2i();
        i2iVar.b = robVar.a();
        i2iVar.a = hbi.b;
        sveVar.e = new sgi(i2iVar);
        zkg.a(1, new ue1(b, new cz(sveVar, 1), kbi.R4, b.c(), (byte) 5));
        return ktgVar;
    }
}
