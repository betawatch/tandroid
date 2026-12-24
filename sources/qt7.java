// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qt7 {
    public final ot7[] a;
    public final long b;

    public qt7(List list) {
        this((ot7[]) list.toArray(new ot7[0]));
    }

    public final qt7 a(ot7... ot7VarArr) {
        if (ot7VarArr.length == 0) {
            return this;
        }
        String str = ayc.a;
        ot7[] ot7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(ot7VarArr2, ot7VarArr2.length + ot7VarArr.length);
        System.arraycopy(ot7VarArr, 0, copyOf, ot7VarArr2.length, ot7VarArr.length);
        return new qt7(this.b, (ot7[]) copyOf);
    }

    public final qt7 b(qt7 qt7Var) {
        return qt7Var == null ? this : a(qt7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qt7.class == obj.getClass()) {
            qt7 qt7Var = (qt7) obj;
            if (Arrays.equals(this.a, qt7Var.a) && this.b == qt7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ghf.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : yz6.l(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public qt7(long j, ot7... ot7VarArr) {
        this.b = j;
        this.a = ot7VarArr;
    }

    public qt7(ot7... ot7VarArr) {
        this(-9223372036854775807L, ot7VarArr);
    }
}
