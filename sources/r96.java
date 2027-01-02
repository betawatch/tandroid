// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r96 extends na {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public r96(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static r96 b(int i, String str) {
        return new r96(4, 0, i, 0, str);
    }

    public static r96 c(int i, int i2, String str) {
        return new r96(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r96)) {
            return false;
        }
        r96 r96Var = (r96) obj;
        int i = r96Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if (i2 == 3 && r96Var.d != this.d) {
            return false;
        }
        if (i2 == 5 && r96Var.f != this.f) {
            return false;
        }
        if ((i2 == 3 || i2 == 4) && r96Var.e != this.e) {
            return false;
        }
        return !(i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) || TextUtils.equals(r96Var.c, this.c);
    }
}
