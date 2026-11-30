// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fi7 {
    public final di7[] a;
    public final long b;

    public fi7(List list) {
        this((di7[]) list.toArray(new di7[0]));
    }

    public final fi7 a(di7... di7VarArr) {
        if (di7VarArr.length == 0) {
            return this;
        }
        String str = egc.a;
        di7[] di7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(di7VarArr2, di7VarArr2.length + di7VarArr.length);
        System.arraycopy(di7VarArr, 0, copyOf, di7VarArr2.length, di7VarArr.length);
        return new fi7(this.b, (di7[]) copyOf);
    }

    public final fi7 b(fi7 fi7Var) {
        return fi7Var == null ? this : a(fi7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fi7.class == obj.getClass()) {
            fi7 fi7Var = (fi7) obj;
            if (Arrays.equals(this.a, fi7Var.a) && this.b == fi7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return pxe.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : uv6.n(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public fi7(long j, di7... di7VarArr) {
        this.b = j;
        this.a = di7VarArr;
    }

    public fi7(di7... di7VarArr) {
        this(-9223372036854775807L, di7VarArr);
    }
}
