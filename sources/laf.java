// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class laf {
    public static s2e a(ynb ynbVar) {
        nwd nwdVar = (nwd) wm7.c().a(nwd.class);
        b2f b2fVar = (b2f) nwdVar.a.c(ynbVar);
        Executor executor = (Executor) nwdVar.b.a.get();
        ytf b = guf.b();
        s2e s2eVar = new s2e(b2fVar, executor);
        eh4 eh4Var = new eh4();
        eh4Var.c = bkf.b;
        jgc jgcVar = new jgc((byte) 19, false);
        jgcVar.c = ynbVar.a();
        jgcVar.b = skf.b;
        eh4Var.d = new dqf(jgcVar);
        c4c.c(1, new re1(b, new oy(eh4Var, 1), vkf.O4, b.c(), (byte) 5));
        return s2eVar;
    }
}
