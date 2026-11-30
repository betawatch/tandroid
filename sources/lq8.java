// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lq8 extends zn5 {
    public final String b;
    public final byte[] c;

    public lq8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lq8.class != obj.getClass()) {
            return false;
        }
        lq8 lq8Var = (lq8) obj;
        return this.b.equals(lq8Var.b) && Arrays.equals(this.c, lq8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ls2.j(527, 31, this.b);
    }

    @Override // zn5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
