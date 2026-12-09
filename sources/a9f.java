// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class a9f {
    public static h1e a(rmb rmbVar) {
        cvd cvdVar = (cvd) mm7.c().a(cvd.class);
        r0f r0fVar = (r0f) cvdVar.a.c(rmbVar);
        Executor executor = (Executor) cvdVar.b.a.get();
        nsf b = vsf.b();
        h1e h1eVar = new h1e(r0fVar, executor);
        rg4 rg4Var = new rg4();
        rg4Var.c = rif.b;
        yxa yxaVar = new yxa((byte) 21, false);
        yxaVar.c = rmbVar.a();
        yxaVar.b = ijf.b;
        rg4Var.d = new tof(yxaVar);
        kwb.c(1, new oe1(b, new oy(rg4Var, 1), ljf.O4, b.c(), (byte) 5));
        return h1eVar;
    }
}
