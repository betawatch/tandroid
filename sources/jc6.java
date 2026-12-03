// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jc6 extends ka {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public jc6(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static jc6 b(int i, String str) {
        return new jc6(4, 0, i, 0, str);
    }

    public static jc6 c(int i, int i2, String str) {
        return new jc6(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jc6)) {
            return false;
        }
        jc6 jc6Var = (jc6) obj;
        int i = jc6Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if (i2 == 3 && jc6Var.d != this.d) {
            return false;
        }
        if (i2 == 5 && jc6Var.f != this.f) {
            return false;
        }
        if ((i2 == 3 || i2 == 4) && jc6Var.e != this.e) {
            return false;
        }
        return !(i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) || TextUtils.equals(jc6Var.c, this.c);
    }
}
