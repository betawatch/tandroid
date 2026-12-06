// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nj0 extends gq5 {
    public final byte[] b;

    public nj0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nj0.class != obj.getClass()) {
            return false;
        }
        nj0 nj0Var = (nj0) obj;
        return this.a.equals(nj0Var.a) && Arrays.equals(this.b, nj0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + gu2.i(527, 31, this.a);
    }
}
