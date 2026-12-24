// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lsa implements jra {
    public final vsa a;

    public lsa(vsa vsaVar) {
        vsaVar.getClass();
        this.a = vsaVar;
    }

    @Override // jra
    public final Object c() {
        return new ksa(this.a.a(null), null, null);
    }

    @Override // jra
    public final void e(Object obj, utc utcVar) {
        byte[] bytes = r96.d.b(ksa.Companion.serializer(), (ksa) obj).getBytes(qn1.a);
        bytes.getClass();
        utcVar.a.write(bytes);
    }

    @Override // jra
    public final Object l(FileInputStream fileInputStream) {
        try {
            r96 r96Var = r96.d;
            String str = new String(mje.b(fileInputStream), qn1.a);
            q6g q6gVar = r96Var.b;
            return (ksa) r96Var.a(ksa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new x23("Cannot parse session data", e);
        }
    }
}
