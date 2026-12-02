// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class nea implements qda {
    public final xea a;

    public nea(xea xeaVar) {
        xeaVar.getClass();
        this.a = xeaVar;
    }

    @Override // qda
    public final Object e() {
        return new mea(this.a.a(null), null, null);
    }

    @Override // qda
    public final void k(Object obj, udc udcVar) {
        byte[] bytes = rz5.d.b(mea.Companion.serializer(), (mea) obj).getBytes(yk1.a);
        bytes.getClass();
        udcVar.a.write(bytes);
    }

    @Override // qda
    public final Object o(FileInputStream fileInputStream) {
        try {
            rz5 rz5Var = rz5.d;
            String str = new String(u0e.b(fileInputStream), yk1.a);
            kpf kpfVar = rz5Var.b;
            return (mea) rz5Var.a(mea.Companion.serializer(), str);
        } catch (Exception e) {
            throw new dz2("Cannot parse session data", e);
        }
    }
}
