// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class cw6 {
    public static final cw6 f = new cw6(new bw6());
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;

    static {
        String str = mhc.a;
        g = "0";
        h = "1";
        i = "2";
        j = "3";
        k = "4";
    }

    public cw6(bw6 bw6Var) {
        long j2 = bw6Var.a;
        long j3 = bw6Var.b;
        long j4 = bw6Var.c;
        float f2 = bw6Var.d;
        float f3 = bw6Var.e;
        this.a = j2;
        this.b = j3;
        this.c = j4;
        this.d = f2;
        this.e = f3;
    }

    public final bw6 a() {
        bw6 bw6Var = new bw6();
        bw6Var.a = this.a;
        bw6Var.b = this.b;
        bw6Var.c = this.c;
        bw6Var.d = this.d;
        bw6Var.e = this.e;
        return bw6Var;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        cw6 cw6Var = f;
        long j2 = cw6Var.a;
        long j3 = this.a;
        if (j3 != j2) {
            bundle.putLong(g, j3);
        }
        long j4 = cw6Var.b;
        long j5 = this.b;
        if (j5 != j4) {
            bundle.putLong(h, j5);
        }
        long j6 = cw6Var.c;
        long j7 = this.c;
        if (j7 != j6) {
            bundle.putLong(i, j7);
        }
        float f2 = cw6Var.d;
        float f3 = this.d;
        if (f3 != f2) {
            bundle.putFloat(j, f3);
        }
        float f4 = cw6Var.e;
        float f5 = this.e;
        if (f5 != f4) {
            bundle.putFloat(k, f5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw6)) {
            return false;
        }
        cw6 cw6Var = (cw6) obj;
        return this.a == cw6Var.a && this.b == cw6Var.b && this.c == cw6Var.c && this.d == cw6Var.d && this.e == cw6Var.e;
    }

    public final int hashCode() {
        long j2 = this.a;
        long j3 = this.b;
        int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.c;
        int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        float f2 = this.d;
        int floatToIntBits = (i3 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.e;
        return floatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }
}
