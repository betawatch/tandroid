// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pja implements sia {
    public final zja a;

    public pja(zja zjaVar) {
        zjaVar.getClass();
        this.a = zjaVar;
    }

    @Override // sia
    public final Object f() {
        return new oja(this.a.a(null), null, null);
    }

    @Override // sia
    public final void h(Object obj, i7f i7fVar) {
        byte[] bytes = n36.d.b(oja.Companion.serializer(), (oja) obj).getBytes(am1.a);
        bytes.getClass();
        i7fVar.a.write(bytes);
    }

    @Override // sia
    public final Object n0(FileInputStream fileInputStream) {
        try {
            n36 n36Var = n36.d;
            String str = new String(hxg.b(fileInputStream), am1.a);
            fm5 fm5Var = n36Var.b;
            return (oja) n36Var.a(oja.Companion.serializer(), str);
        } catch (Exception e) {
            throw new wz2("Cannot parse session data", e);
        }
    }
}
