// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class io extends vm5 {
    public final String b;
    public final String c;
    public final short d;
    public final byte[] e;

    /* JADX WARN: Multi-variable type inference failed */
    public io(int i, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override // vm5, ah7
    public final void b(pu6 pu6Var) {
        pu6Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || io.class != obj.getClass()) {
            return false;
        }
        io ioVar = (io) obj;
        return this.d == ioVar.d && this.b.equals(ioVar.b) && Objects.equals(this.c, ioVar.c) && Arrays.equals(this.e, ioVar.e);
    }

    public final int hashCode() {
        int j = ks2.j((527 + this.d) * 31, 31, this.b);
        String str = this.c;
        return Arrays.hashCode(this.e) + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // vm5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
