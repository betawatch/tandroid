// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class am1 extends bx5 implements zl1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final bx5[] g;

    public am1(String str, int i, int i2, long j, long j2, bx5[] bx5VarArr) {
        super("CHAP");
        String str2;
        nif.f(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = bx5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            bx5 bx5Var = bx5VarArr[i3];
            if (bx5Var instanceof s3c) {
                s3c s3cVar = (s3c) bx5Var;
                uz5 uz5Var = s3cVar.c;
                if (s3cVar.a.equals("TIT2") && !uz5Var.isEmpty()) {
                    str2 = (String) uz5Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new sa6(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = bx5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || am1.class != obj.getClass()) {
            return false;
        }
        am1 am1Var = (am1) obj;
        return this.c == am1Var.c && this.d == am1Var.d && this.e == am1Var.e && this.f == am1Var.f && this.b.equals(am1Var.b) && Arrays.equals(this.g, am1Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
