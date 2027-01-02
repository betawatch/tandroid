// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tg7 {
    public final rg7[] a;
    public final long b;

    public tg7(List list) {
        this((rg7[]) list.toArray(new rg7[0]));
    }

    public final tg7 a(rg7... rg7VarArr) {
        if (rg7VarArr.length == 0) {
            return this;
        }
        String str = ojf.a;
        rg7[] rg7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(rg7VarArr2, rg7VarArr2.length + rg7VarArr.length);
        System.arraycopy(rg7VarArr, 0, copyOf, rg7VarArr2.length, rg7VarArr.length);
        return new tg7(this.b, (rg7[]) copyOf);
    }

    public final tg7 b(tg7 tg7Var) {
        return tg7Var == null ? this : a(tg7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tg7.class == obj.getClass()) {
            tg7 tg7Var = (tg7) obj;
            if (Arrays.equals(this.a, tg7Var.a) && this.b == tg7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return vd4.h(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : tm6.o(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public tg7(long j, rg7... rg7VarArr) {
        this.b = j;
        this.a = rg7VarArr;
    }

    public tg7(rg7... rg7VarArr) {
        this(-9223372036854775807L, rg7VarArr);
    }
}
