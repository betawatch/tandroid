// default package

import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class b1f extends xv5 {
    public String e;
    public String f;
    public String g;
    public final StringBuilder h;
    public String i;
    public boolean j;
    public boolean k;
    public boolean l;
    public a00 m;

    public b1f(int i) {
        super(i, (byte) 2);
        this.h = new StringBuilder();
        this.j = false;
        this.k = false;
        this.l = false;
    }

    public final void A() {
        if (this.m == null) {
            this.m = new a00();
        }
        String str = this.g;
        StringBuilder sb = this.h;
        if (str != null) {
            String trim = str.trim();
            this.g = trim;
            if (trim.length() > 0) {
                String sb2 = this.k ? sb.length() > 0 ? sb.toString() : this.i : this.j ? "" : null;
                a00 a00Var = this.m;
                String str2 = this.g;
                int c = a00Var.c(str2);
                if (c != -1) {
                    a00Var.c[c] = sb2;
                } else {
                    int i = a00Var.a;
                    int i2 = i + 1;
                    if (i2 < i) {
                        ld6.l("Must be true");
                        return;
                    }
                    String[] strArr = a00Var.b;
                    int length = strArr.length;
                    if (length < i2) {
                        int i3 = length >= 4 ? i << 1 : 4;
                        if (i2 <= i3) {
                            i2 = i3;
                        }
                        String[] strArr2 = new String[i2];
                        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i2));
                        a00Var.b = strArr2;
                        String[] strArr3 = a00Var.c;
                        String[] strArr4 = new String[i2];
                        System.arraycopy(strArr3, 0, strArr4, 0, Math.min(strArr3.length, i2));
                        a00Var.c = strArr4;
                    }
                    String[] strArr5 = a00Var.b;
                    int i4 = a00Var.a;
                    strArr5[i4] = str2;
                    a00Var.c[i4] = sb2;
                    a00Var.a = i4 + 1;
                }
            }
        }
        this.g = null;
        this.j = false;
        this.k = false;
        xv5.t(sb);
        this.i = null;
    }

    @Override // xv5
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public b1f s() {
        this.e = null;
        this.f = null;
        this.g = null;
        xv5.t(this.h);
        this.i = null;
        this.j = false;
        this.k = false;
        this.l = false;
        this.m = null;
        return this;
    }

    public final void u(char c) {
        String valueOf = String.valueOf(c);
        String str = this.g;
        if (str != null) {
            valueOf = str.concat(valueOf);
        }
        this.g = valueOf;
    }

    public final void v(char c) {
        this.k = true;
        String str = this.i;
        StringBuilder sb = this.h;
        if (str != null) {
            sb.append(str);
            this.i = null;
        }
        sb.append(c);
    }

    public final void w(String str) {
        this.k = true;
        String str2 = this.i;
        StringBuilder sb = this.h;
        if (str2 != null) {
            sb.append(str2);
            this.i = null;
        }
        if (sb.length() == 0) {
            this.i = str;
        } else {
            sb.append(str);
        }
    }

    public final void x(int[] iArr) {
        this.k = true;
        String str = this.i;
        StringBuilder sb = this.h;
        if (str != null) {
            sb.append(str);
            this.i = null;
        }
        for (int i : iArr) {
            sb.appendCodePoint(i);
        }
    }

    public final void y(String str) {
        String str2 = this.e;
        if (str2 != null) {
            str = str2.concat(str);
        }
        this.e = str;
        this.f = str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    public final String z() {
        String str = this.e;
        if (str != null && str.length() != 0) {
            return this.e;
        }
        ld6.l("Must be false");
        return null;
    }
}
