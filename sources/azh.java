// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class azh {
    public static ppg a(jmb jmbVar) {
        mjg mjgVar = (mjg) ym7.c().a(mjg.class);
        woh wohVar = (woh) mjgVar.a.c(jmbVar);
        Executor executor = (Executor) mjgVar.b.a.get();
        sgi b = ahi.b();
        ppg ppgVar = new ppg(wohVar, executor);
        rse rseVar = new rse((byte) 4);
        rseVar.d = x6i.b;
        ck9 ck9Var = new ck9((byte) 28, false);
        ck9Var.c = jmbVar.a();
        ck9Var.b = o7i.b;
        rseVar.e = new yci(ck9Var);
        fhg.a(1, new te1(b, new cz(rseVar, 1), r7i.R4, b.c(), (byte) 5));
        return ppgVar;
    }
}
