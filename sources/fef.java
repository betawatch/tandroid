// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class fef {
    public static p6e a(rqb rqbVar) {
        m0e m0eVar = (m0e) eo7.c().a(m0e.class);
        y5f y5fVar = (y5f) m0eVar.a.c(rqbVar);
        Executor executor = (Executor) m0eVar.b.a.get();
        uxf b = cyf.b();
        p6e p6eVar = new p6e(y5fVar, executor);
        qac qacVar = new qac((byte) 4);
        qacVar.d = ynf.b;
        awb awbVar = new awb((byte) 18, false);
        awbVar.c = rqbVar.a();
        awbVar.b = pof.b;
        qacVar.e = new auf(awbVar);
        m0c.c(1, new ne1(b, new oy(qacVar, 1), sof.O4, b.c(), (byte) 5));
        return p6eVar;
    }
}
