// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uga implements xfa {
    public final eha a;

    public uga(eha ehaVar) {
        ehaVar.getClass();
        this.a = ehaVar;
    }

    @Override // xfa
    public final Object d() {
        return new tga(this.a.a(null), null, null);
    }

    @Override // xfa
    public final void l(Object obj, lgc lgcVar) {
        byte[] bytes = b16.d.b(tga.Companion.serializer(), (tga) obj).getBytes(rl1.a);
        bytes.getClass();
        lgcVar.a.write(bytes);
    }

    @Override // xfa
    public final Object p(FileInputStream fileInputStream) {
        try {
            b16 b16Var = b16.d;
            String str = new String(o3e.b(fileInputStream), rl1.a);
            esf esfVar = b16Var.b;
            return (tga) b16Var.a(tga.Companion.serializer(), str);
        } catch (Exception e) {
            throw new b03("Cannot parse session data", e);
        }
    }
}
