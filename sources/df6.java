// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class df6 extends na {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public df6(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static df6 b(int i, String str) {
        return new df6(4, 0, i, 0, str);
    }

    public static df6 c(int i, int i2, String str) {
        return new df6(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof df6)) {
            return false;
        }
        df6 df6Var = (df6) obj;
        int i = df6Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if (i2 == 3 && df6Var.d != this.d) {
            return false;
        }
        if (i2 == 5 && df6Var.f != this.f) {
            return false;
        }
        if ((i2 == 3 || i2 == 4) && df6Var.e != this.e) {
            return false;
        }
        return !(i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) || TextUtils.equals(df6Var.c, this.c);
    }
}
