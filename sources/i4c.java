// default package

import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class i4c extends y06 {
    public String e;
    public String f;
    public String g;
    public final StringBuilder h;
    public String i;
    public boolean j;
    public boolean k;
    public boolean l;
    public pz m;

    public i4c(int i) {
        super(i, (byte) 2);
        this.h = new StringBuilder();
        this.j = false;
        this.k = false;
        this.l = false;
    }

    public final void A() {
        if (this.m == null) {
            this.m = new pz();
        }
        String str = this.g;
        StringBuilder sb = this.h;
        if (str != null) {
            String trim = str.trim();
            this.g = trim;
            if (trim.length() > 0) {
                String sb2 = this.k ? sb.length() > 0 ? sb.toString() : this.i : this.j ? "" : null;
                pz pzVar = this.m;
                String str2 = this.g;
                int h = pzVar.h(str2);
                if (h != -1) {
                    pzVar.c[h] = sb2;
                } else {
                    int i = pzVar.a;
                    int i2 = i + 1;
                    if (i2 < i) {
                        ji6.j("Must be true");
                        return;
                    }
                    String[] strArr = pzVar.b;
                    int length = strArr.length;
                    if (length < i2) {
                        int i3 = length >= 4 ? i << 1 : 4;
                        if (i2 <= i3) {
                            i2 = i3;
                        }
                        String[] strArr2 = new String[i2];
                        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i2));
                        pzVar.b = strArr2;
                        String[] strArr3 = pzVar.c;
                        String[] strArr4 = new String[i2];
                        System.arraycopy(strArr3, 0, strArr4, 0, Math.min(strArr3.length, i2));
                        pzVar.c = strArr4;
                    }
                    String[] strArr5 = pzVar.b;
                    int i4 = pzVar.a;
                    strArr5[i4] = str2;
                    pzVar.c[i4] = sb2;
                    pzVar.a = i4 + 1;
                }
            }
        }
        this.g = null;
        this.j = false;
        this.k = false;
        y06.t(sb);
        this.i = null;
    }

    @Override // y06
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public i4c s() {
        this.e = null;
        this.f = null;
        this.g = null;
        y06.t(this.h);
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
        ji6.j("Must be false");
        return null;
    }
}
