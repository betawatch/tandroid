// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sk1 extends qn5 implements rk1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final qn5[] g;

    public sk1(String str, int i, int i2, long j, long j2, qn5[] qn5VarArr) {
        super("CHAP");
        String str2;
        kze.f(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = qn5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            qn5 qn5Var = qn5VarArr[i3];
            if (qn5Var instanceof kob) {
                kob kobVar = (kob) qn5Var;
                kq5 kq5Var = kobVar.c;
                if (kobVar.a.equals("TIT2") && !kq5Var.isEmpty()) {
                    str2 = (String) kq5Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new u06(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = qn5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sk1.class != obj.getClass()) {
            return false;
        }
        sk1 sk1Var = (sk1) obj;
        return this.c == sk1Var.c && this.d == sk1Var.d && this.e == sk1Var.e && this.f == sk1Var.f && this.b.equals(sk1Var.b) && Arrays.equals(this.g, sk1Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
