// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ce6 extends ma {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public ce6(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static ce6 b(int i, String str) {
        return new ce6(4, 0, i, 0, str);
    }

    public static ce6 c(int i, int i2, String str) {
        return new ce6(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce6)) {
            return false;
        }
        ce6 ce6Var = (ce6) obj;
        int i = ce6Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if (i2 == 3 && ce6Var.d != this.d) {
            return false;
        }
        if (i2 == 5 && ce6Var.f != this.f) {
            return false;
        }
        if ((i2 == 3 || i2 == 4) && ce6Var.e != this.e) {
            return false;
        }
        return !(i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) || TextUtils.equals(ce6Var.c, this.c);
    }
}
