// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iq extends xx5 {
    public final String b;
    public final String c;
    public final short d;
    public final byte[] e;

    /* JADX WARN: Multi-variable type inference failed */
    public iq(int i, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override // xx5, ws7
    public final void b(d67 d67Var) {
        d67Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iq.class != obj.getClass()) {
            return false;
        }
        iq iqVar = (iq) obj;
        return this.d == iqVar.d && this.b.equals(iqVar.b) && Objects.equals(this.c, iqVar.c) && Arrays.equals(this.e, iqVar.e);
    }

    public final int hashCode() {
        int k = rw2.k((527 + this.d) * 31, 31, this.b);
        String str = this.c;
        return Arrays.hashCode(this.e) + ((k + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // xx5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
