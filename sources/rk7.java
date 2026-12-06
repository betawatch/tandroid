// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rk7 {
    public final pk7[] a;
    public final long b;

    public rk7(List list) {
        this((pk7[]) list.toArray(new pk7[0]));
    }

    public final rk7 a(pk7... pk7VarArr) {
        if (pk7VarArr.length == 0) {
            return this;
        }
        String str = dkc.a;
        pk7[] pk7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(pk7VarArr2, pk7VarArr2.length + pk7VarArr.length);
        System.arraycopy(pk7VarArr, 0, copyOf, pk7VarArr2.length, pk7VarArr.length);
        return new rk7(this.b, (pk7[]) copyOf);
    }

    public final rk7 b(rk7 rk7Var) {
        return rk7Var == null ? this : a(rk7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rk7.class == obj.getClass()) {
            rk7 rk7Var = (rk7) obj;
            if (Arrays.equals(this.a, rk7Var.a) && this.b == rk7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return l1f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : ez6.n(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public rk7(long j, pk7... pk7VarArr) {
        this.b = j;
        this.a = pk7VarArr;
    }

    public rk7(pk7... pk7VarArr) {
        this(-9223372036854775807L, pk7VarArr);
    }
}
