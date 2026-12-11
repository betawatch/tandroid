// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bl1 extends jr5 implements al1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final jr5[] g;

    public bl1(String str, int i, int i2, long j, long j2, jr5[] jr5VarArr) {
        super("CHAP");
        String str2;
        g5f.f(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = jr5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            jr5 jr5Var = jr5VarArr[i3];
            if (jr5Var instanceof stb) {
                stb stbVar = (stb) jr5Var;
                bu5 bu5Var = stbVar.c;
                if (stbVar.a.equals("TIT2") && !bu5Var.isEmpty()) {
                    str2 = (String) bu5Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new m46(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = jr5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bl1.class != obj.getClass()) {
            return false;
        }
        bl1 bl1Var = (bl1) obj;
        return this.c == bl1Var.c && this.d == bl1Var.d && this.e == bl1Var.e && this.f == bl1Var.f && this.b.equals(bl1Var.b) && Arrays.equals(this.g, bl1Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
