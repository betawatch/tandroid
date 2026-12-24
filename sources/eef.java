// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class eef {
    public static p6e a(rqb rqbVar) {
        m0e m0eVar = (m0e) eo7.c().a(m0e.class);
        x5f x5fVar = (x5f) m0eVar.a.c(rqbVar);
        Executor executor = (Executor) m0eVar.b.a.get();
        uxf b = cyf.b();
        p6e p6eVar = new p6e(x5fVar, executor);
        qac qacVar = new qac((byte) 4);
        qacVar.d = xnf.b;
        awb awbVar = new awb((byte) 18, false);
        awbVar.c = rqbVar.a();
        awbVar.b = oof.b;
        qacVar.e = new auf(awbVar);
        m0c.c(1, new ne1(b, new oy(qacVar, 1), rof.O4, b.c(), (byte) 5));
        return p6eVar;
    }
}
