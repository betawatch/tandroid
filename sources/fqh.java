// default package

import java.nio.charset.Charset;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fqh {
    public final Object a;

    public fqh(zph zphVar) {
        Charset charset = xqh.a;
        this.a = zphVar;
        zphVar.a = this;
    }

    public final void a(int i, Object obj, msh mshVar) {
        zph zphVar = (zph) this.a;
        zphVar.i(i, 3);
        mshVar.b((bph) obj, zphVar.a);
        zphVar.i(i, 4);
    }

    public final void b(int i, Object obj, msh mshVar) {
        bph bphVar = (bph) obj;
        zph zphVar = (zph) this.a;
        zphVar.j((i << 3) | 2);
        zphVar.j(bphVar.a(mshVar));
        mshVar.b(bphVar, zphVar.a);
    }

    public fqh(pb5 pb5Var) {
        this.a = pb5Var;
    }
}
