// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sy6 {
    public static final sy6 f = new sy6(new ry6());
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
        String str = wkc.a;
        g = "0";
        h = "1";
        i = "2";
        j = "3";
        k = "4";
    }

    public sy6(ry6 ry6Var) {
        long j2 = ry6Var.a;
        long j3 = ry6Var.b;
        long j4 = ry6Var.c;
        float f2 = ry6Var.d;
        float f3 = ry6Var.e;
        this.a = j2;
        this.b = j3;
        this.c = j4;
        this.d = f2;
        this.e = f3;
    }

    public final ry6 a() {
        ry6 ry6Var = new ry6();
        ry6Var.a = this.a;
        ry6Var.b = this.b;
        ry6Var.c = this.c;
        ry6Var.d = this.d;
        ry6Var.e = this.e;
        return ry6Var;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        sy6 sy6Var = f;
        long j2 = sy6Var.a;
        long j3 = this.a;
        if (j3 != j2) {
            bundle.putLong(g, j3);
        }
        long j4 = sy6Var.b;
        long j5 = this.b;
        if (j5 != j4) {
            bundle.putLong(h, j5);
        }
        long j6 = sy6Var.c;
        long j7 = this.c;
        if (j7 != j6) {
            bundle.putLong(i, j7);
        }
        float f2 = sy6Var.d;
        float f3 = this.d;
        if (f3 != f2) {
            bundle.putFloat(j, f3);
        }
        float f4 = sy6Var.e;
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
        if (!(obj instanceof sy6)) {
            return false;
        }
        sy6 sy6Var = (sy6) obj;
        return this.a == sy6Var.a && this.b == sy6Var.b && this.c == sy6Var.c && this.d == sy6Var.d && this.e == sy6Var.e;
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
