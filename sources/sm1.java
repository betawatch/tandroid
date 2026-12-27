// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sm1 extends zx5 implements rm1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final zx5[] g;

    public sm1(String str, int i, int i2, long j, long j2, zx5[] zx5VarArr) {
        super("CHAP");
        String str2;
        i4h.f(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = zx5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            zx5 zx5Var = zx5VarArr[i3];
            if (zx5Var instanceof yod) {
                yod yodVar = (yod) zx5Var;
                t06 t06Var = yodVar.c;
                if (yodVar.a.equals("TIT2") && !t06Var.isEmpty()) {
                    str2 = (String) t06Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new sb6(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = zx5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sm1.class != obj.getClass()) {
            return false;
        }
        sm1 sm1Var = (sm1) obj;
        return this.c == sm1Var.c && this.d == sm1Var.d && this.e == sm1Var.e && this.f == sm1Var.f && this.b.equals(sm1Var.b) && Arrays.equals(this.g, sm1Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
