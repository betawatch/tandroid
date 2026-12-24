// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ox8 extends us5 {
    public final String b;
    public final byte[] c;

    public ox8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ox8.class != obj.getClass()) {
            return false;
        }
        ox8 ox8Var = (ox8) obj;
        return this.b.equals(ox8Var.b) && Arrays.equals(this.c, ox8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + xu2.h(527, 31, this.b);
    }

    @Override // us5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
