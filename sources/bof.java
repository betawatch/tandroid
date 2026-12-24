// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class bof {
    public static cge a(lyb lybVar) {
        x9e x9eVar = (x9e) fu7.c().a(x9e.class);
        jff jffVar = (jff) x9eVar.a.c(lybVar);
        Executor executor = (Executor) x9eVar.b.a.get();
        e7g b = m7g.b();
        cge cgeVar = new cge(jffVar, executor);
        oic oicVar = new oic((byte) 4);
        oicVar.d = jxf.b;
        e6b e6bVar = new e6b((byte) 22, false);
        e6bVar.c = lybVar.a();
        e6bVar.b = ayf.b;
        oicVar.e = new k3g(e6bVar);
        ide.a(1, new ig1(b, new tz(oicVar, 1), dyf.R4, b.c(), (byte) 5));
        return cgeVar;
    }
}
