// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bf6 extends na {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public bf6(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static bf6 b(int i, String str) {
        return new bf6(4, 0, i, 0, str);
    }

    public static bf6 c(int i, int i2, String str) {
        return new bf6(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bf6)) {
            return false;
        }
        bf6 bf6Var = (bf6) obj;
        int i = bf6Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if (i2 == 3 && bf6Var.d != this.d) {
            return false;
        }
        if (i2 == 5 && bf6Var.f != this.f) {
            return false;
        }
        if ((i2 == 3 || i2 == 4) && bf6Var.e != this.e) {
            return false;
        }
        return !(i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) || TextUtils.equals(bf6Var.c, this.c);
    }
}
