// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ib3 extends na {
    public final int c;
    public final int d;
    public final int e;
    public final CharSequence f;
    public final String g;
    public final int h;

    public ib3(int i, int i2, int i3, int i4, CharSequence charSequence, String str) {
        super(2, false);
        this.h = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = charSequence;
        this.g = str;
    }

    public static ib3 b(CharSequence charSequence, String str) {
        return new ib3(-1, 0, 0, 0, charSequence, str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ib3)) {
            return false;
        }
        ib3 ib3Var = (ib3) obj;
        CharSequence charSequence = ib3Var.f;
        int i = ib3Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        CharSequence charSequence2 = this.f;
        if (i2 == 1 || i2 == 4 || i2 == 3 || i2 == 5) {
            return TextUtils.equals(charSequence2, charSequence);
        }
        if (i2 == 2) {
            return ib3Var.h == this.h && TextUtils.equals(charSequence2, charSequence) && ib3Var.d == this.d && ib3Var.e == this.e && ib3Var.c == this.c;
        }
        return true;
    }

    public ib3(int i, String str) {
        super(i, false);
        this.f = str;
    }
}
