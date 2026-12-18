// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class olf {
    public static lde a(kwb kwbVar) {
        i7e i7eVar = (i7e) ts7.c().a(i7e.class);
        wcf wcfVar = (wcf) i7eVar.a.c(kwbVar);
        Executor executor = (Executor) i7eVar.b.a.get();
        s4g b = a5g.b();
        lde ldeVar = new lde(wcfVar, executor);
        wk4 wk4Var = new wk4();
        wk4Var.c = wuf.b;
        hsa hsaVar = new hsa((byte) 23, false);
        hsaVar.c = kwbVar.a();
        hsaVar.b = nvf.b;
        wk4Var.d = new y0g(hsaVar);
        mke.a(1, new if1(b, new ty(wk4Var, 1), qvf.R4, b.c(), (byte) 5));
        return ldeVar;
    }
}
