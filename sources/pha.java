// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pha implements sga {
    public final zha a;

    public pha(zha zhaVar) {
        zhaVar.getClass();
        this.a = zhaVar;
    }

    @Override // sga
    public final Object d() {
        return new oha(this.a.a(null), null, null);
    }

    @Override // sga
    public final void n(Object obj, fhc fhcVar) {
        byte[] bytes = g26.d.b(oha.Companion.serializer(), (oha) obj).getBytes(wl1.a);
        bytes.getClass();
        fhcVar.a.write(bytes);
    }

    @Override // sga
    public final Object p(FileInputStream fileInputStream) {
        try {
            g26 g26Var = g26.d;
            String str = new String(h4e.b(fileInputStream), wl1.a);
            xsf xsfVar = g26Var.b;
            return (oha) g26Var.a(oha.Companion.serializer(), str);
        } catch (Exception e) {
            throw new g03("Cannot parse session data", e);
        }
    }
}
