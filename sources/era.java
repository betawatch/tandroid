// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class era implements cqa {
    public final ora a;

    public era(ora oraVar) {
        oraVar.getClass();
        this.a = oraVar;
    }

    @Override // cqa
    public final Object c() {
        return new dra(this.a.a(null), null, null);
    }

    @Override // cqa
    public final void f(Object obj, mbe mbeVar) {
        byte[] bytes = h96.d.b(dra.Companion.serializer(), (dra) obj).getBytes(jn1.a);
        bytes.getClass();
        mbeVar.a.write(bytes);
    }

    @Override // cqa
    public final Object g(FileInputStream fileInputStream) {
        try {
            h96 h96Var = h96.d;
            String str = new String(k1g.b(fileInputStream), jn1.a);
            hoh hohVar = h96Var.b;
            return (dra) h96Var.a(dra.Companion.serializer(), str);
        } catch (Exception e) {
            throw new o23("Cannot parse session data", e);
        }
    }
}
