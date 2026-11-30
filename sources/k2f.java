// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class k2f {
    public static yud a(ugb ugbVar) {
        uod uodVar = (uod) rh7.c().a(uod.class);
        jue jueVar = (jue) uodVar.a.c(ugbVar);
        Executor executor = (Executor) uodVar.b.a.get();
        fmf b = nmf.b();
        yud yudVar = new yud(jueVar, executor);
        f0c f0cVar = new f0c();
        f0cVar.c = jcf.b;
        z9b z9bVar = new z9b((byte) 21, false);
        z9bVar.c = ugbVar.a();
        z9bVar.b = adf.b;
        f0cVar.d = new lif(z9bVar);
        mqb.c(1, new fd1(b, new qx(f0cVar, 1), ddf.O4, b.c(), (byte) 4));
        return yudVar;
    }
}
