// default package

import java.nio.charset.Charset;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qoh {
    public final Object a;

    public qoh(koh kohVar) {
        Charset charset = iph.a;
        this.a = kohVar;
        kohVar.a = this;
    }

    public final void a(int i, Object obj, xqh xqhVar) {
        koh kohVar = (koh) this.a;
        kohVar.i(i, 3);
        xqhVar.b((mnh) obj, kohVar.a);
        kohVar.i(i, 4);
    }

    public final void b(int i, Object obj, xqh xqhVar) {
        mnh mnhVar = (mnh) obj;
        koh kohVar = (koh) this.a;
        kohVar.j((i << 3) | 2);
        kohVar.j(mnhVar.a(xqhVar));
        xqhVar.b(mnhVar, kohVar.a);
    }

    public qoh(ob5 ob5Var) {
        this.a = ob5Var;
    }
}
