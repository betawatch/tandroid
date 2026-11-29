// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class aa3 extends ka {
    public final int c;
    public final int d;
    public final int e;
    public final CharSequence f;
    public final String g;
    public final int h;

    public aa3(int i, int i2, int i3, int i4, CharSequence charSequence, String str) {
        super(2, false);
        this.h = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = charSequence;
        this.g = str;
    }

    public static aa3 b(CharSequence charSequence, String str) {
        return new aa3(-1, 0, 0, 0, charSequence, str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aa3)) {
            return false;
        }
        aa3 aa3Var = (aa3) obj;
        CharSequence charSequence = aa3Var.f;
        int i = aa3Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        CharSequence charSequence2 = this.f;
        if (i2 == 1 || i2 == 4 || i2 == 3 || i2 == 5) {
            return TextUtils.equals(charSequence2, charSequence);
        }
        if (i2 == 2) {
            return aa3Var.h == this.h && TextUtils.equals(charSequence2, charSequence) && aa3Var.d == this.d && aa3Var.e == this.e && aa3Var.c == this.c;
        }
        return true;
    }

    public aa3(int i, String str) {
        super(i, false);
        this.f = str;
    }
}
