// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uqa implements spa {
    public final era a;

    public uqa(era eraVar) {
        eraVar.getClass();
        this.a = eraVar;
    }

    @Override // spa
    public final Object c() {
        return new tqa(this.a.a(null), null, null);
    }

    @Override // spa
    public final void e(Object obj, mrc mrcVar) {
        byte[] bytes = j86.d.b(tqa.Companion.serializer(), (tqa) obj).getBytes(sm1.a);
        bytes.getClass();
        mrcVar.a.write(bytes);
    }

    @Override // spa
    public final Object f(FileInputStream fileInputStream) {
        try {
            j86 j86Var = j86.d;
            String str = new String(wge.b(fileInputStream), sm1.a);
            e4g e4gVar = j86Var.b;
            return (tqa) j86Var.a(tqa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new v13("Cannot parse session data", e);
        }
    }
}
