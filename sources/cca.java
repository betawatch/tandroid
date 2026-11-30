// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cca implements fba {
    public final mca a;

    public cca(mca mcaVar) {
        mcaVar.getClass();
        this.a = mcaVar;
    }

    @Override // fba
    public final Object e() {
        return new bca(this.a.a(null), null, null);
    }

    @Override // fba
    public final void n(Object obj, gbc gbcVar) {
        byte[] bytes = rx5.d.b(bca.Companion.serializer(), (bca) obj).getBytes(mk1.a);
        bytes.getClass();
        gbcVar.a.write(bytes);
    }

    @Override // fba
    public final Object q(FileInputStream fileInputStream) {
        try {
            rx5 rx5Var = rx5.d;
            String str = new String(pxd.b(fileInputStream), mk1.a);
            pmf pmfVar = rx5Var.b;
            return (bca) rx5Var.a(bca.Companion.serializer(), str);
        } catch (Exception e) {
            throw new iy2("Cannot parse session data", e);
        }
    }
}
