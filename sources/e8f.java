// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class e8f {
    public static o0e a(vlb vlbVar) {
        kud kudVar = (kud) gl7.c().a(kud.class);
        xze xzeVar = (xze) kudVar.a.c(vlbVar);
        Executor executor = (Executor) kudVar.b.a.get();
        urf b = csf.b();
        o0e o0eVar = new o0e(xzeVar, executor);
        ng4 ng4Var = new ng4();
        ng4Var.c = yhf.b;
        cxa cxaVar = new cxa((byte) 21, false);
        cxaVar.c = vlbVar.a();
        cxaVar.b = pif.b;
        ng4Var.d = new aof(cxaVar);
        pvb.c(1, new je1(b, new jy(ng4Var, 1), sif.O4, b.c(), (byte) 5));
        return o0eVar;
    }
}
