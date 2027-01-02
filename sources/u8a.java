// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u8a implements y7a {
    public final e9a a;

    public u8a(e9a e9aVar) {
        e9aVar.getClass();
        this.a = e9aVar;
    }

    @Override // y7a
    public final Object e() {
        return new t8a(this.a.a(null), null, null);
    }

    @Override // y7a
    public final void g(Object obj, mff mffVar) {
        byte[] bytes = ay5.d.b(t8a.Companion.serializer(), (t8a) obj).getBytes(al1.a);
        bytes.getClass();
        mffVar.a.write(bytes);
    }

    @Override // y7a
    public final Object k(FileInputStream fileInputStream) {
        try {
            ay5 ay5Var = ay5.d;
            String str = new String(j5h.b(fileInputStream), al1.a);
            hjh hjhVar = ay5Var.b;
            return (t8a) ay5Var.a(t8a.Companion.serializer(), str);
        } catch (Exception e) {
            throw new hx2("Cannot parse session data", e);
        }
    }
}
