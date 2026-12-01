// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mea implements pda {
    public final wea a;

    public mea(wea weaVar) {
        weaVar.getClass();
        this.a = weaVar;
    }

    @Override // pda
    public final Object e() {
        return new lea(this.a.a(null), null, null);
    }

    @Override // pda
    public final void k(Object obj, sdc sdcVar) {
        byte[] bytes = sz5.d.b(lea.Companion.serializer(), (lea) obj).getBytes(yk1.a);
        bytes.getClass();
        sdcVar.a.write(bytes);
    }

    @Override // pda
    public final Object o(FileInputStream fileInputStream) {
        try {
            sz5 sz5Var = sz5.d;
            String str = new String(t0e.b(fileInputStream), yk1.a);
            jpf jpfVar = sz5Var.b;
            return (lea) sz5Var.a(lea.Companion.serializer(), str);
        } catch (Exception e) {
            throw new dz2("Cannot parse session data", e);
        }
    }
}
