// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dsa implements bra {
    public final nsa a;

    public dsa(nsa nsaVar) {
        nsaVar.getClass();
        this.a = nsaVar;
    }

    @Override // bra
    public final Object c() {
        return new csa(this.a.a(null), null, null);
    }

    @Override // bra
    public final void f(Object obj, yce yceVar) {
        byte[] bytes = j96.d.b(csa.Companion.serializer(), (csa) obj).getBytes(kn1.a);
        bytes.getClass();
        yceVar.a.write(bytes);
    }

    @Override // bra
    public final Object g(FileInputStream fileInputStream) {
        try {
            j96 j96Var = j96.d;
            String str = new String(t2g.b(fileInputStream), kn1.a);
            wph wphVar = j96Var.b;
            return (csa) j96Var.a(csa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new p23("Cannot parse session data", e);
        }
    }
}
