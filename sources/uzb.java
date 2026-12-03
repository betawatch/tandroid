// default package

import java.util.Locale;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class uzb extends ey5 {
    public String e;
    public String f;
    public String g;
    public final StringBuilder h;
    public String i;
    public boolean j;
    public boolean k;
    public boolean l;
    public ez m;

    public uzb(int i) {
        super(i, (byte) 2);
        this.h = new StringBuilder();
        this.j = false;
        this.k = false;
        this.l = false;
    }

    public final void A() {
        if (this.m == null) {
            this.m = new ez();
        }
        String str = this.g;
        StringBuilder sb = this.h;
        if (str != null) {
            String trim = str.trim();
            this.g = trim;
            if (trim.length() > 0) {
                String sb2 = this.k ? sb.length() > 0 ? sb.toString() : this.i : this.j ? "" : null;
                ez ezVar = this.m;
                String str2 = this.g;
                int h = ezVar.h(str2);
                if (h != -1) {
                    ezVar.c[h] = sb2;
                } else {
                    int i = ezVar.a;
                    int i2 = i + 1;
                    if (i2 < i) {
                        nf6.i("Must be true");
                        return;
                    }
                    String[] strArr = ezVar.b;
                    int length = strArr.length;
                    if (length < i2) {
                        int i3 = length >= 4 ? i << 1 : 4;
                        if (i2 <= i3) {
                            i2 = i3;
                        }
                        String[] strArr2 = new String[i2];
                        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i2));
                        ezVar.b = strArr2;
                        String[] strArr3 = ezVar.c;
                        String[] strArr4 = new String[i2];
                        System.arraycopy(strArr3, 0, strArr4, 0, Math.min(strArr3.length, i2));
                        ezVar.c = strArr4;
                    }
                    String[] strArr5 = ezVar.b;
                    int i4 = ezVar.a;
                    strArr5[i4] = str2;
                    ezVar.c[i4] = sb2;
                    ezVar.a = i4 + 1;
                }
            }
        }
        this.g = null;
        this.j = false;
        this.k = false;
        ey5.t(sb);
        this.i = null;
    }

    @Override // ey5
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public uzb s() {
        this.e = null;
        this.f = null;
        this.g = null;
        ey5.t(this.h);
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
        nf6.i("Must be false");
        return null;
    }
}
