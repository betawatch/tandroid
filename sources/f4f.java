// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class f4f {
    public static rwd a(bib bibVar) {
        mqd mqdVar = (mqd) ui7.c().a(mqd.class);
        cwe cweVar = (cwe) mqdVar.a.c(bibVar);
        Executor executor = (Executor) mqdVar.b.a.get();
        xnf b = fof.b();
        rwd rwdVar = new rwd(cweVar, executor);
        ie4 ie4Var = new ie4();
        ie4Var.c = bef.b;
        gbb gbbVar = new gbb((byte) 21, false);
        gbbVar.c = bibVar.a();
        gbbVar.b = sef.b;
        ie4Var.d = new dkf(gbbVar);
        irb.c(1, new fd1(b, new qx(ie4Var, 1), vef.O4, b.c(), (byte) 4));
        return rwdVar;
    }
}
