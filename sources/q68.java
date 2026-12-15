// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class q68 extends y1 {
    public final p68 a = new p68();
    public final ad6 b = new ad6();

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fe, code lost:
    
        if (r3 != r4) goto L55;
     */
    @Override // y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(CharSequence charSequence) {
        int b;
        int i;
        ad6 ad6Var = this.b;
        StringBuilder sb = ad6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = dt8.F(ad6Var.a);
            if (F == 0) {
                int c = t6f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    ad6Var.a = 2;
                    ad6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        ad6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = v3f.b(i2, charSequence);
                if (b != -1) {
                    ad6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        ad6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && ad6Var.d.length() <= 999) {
                        String sb2 = ad6Var.d.toString();
                        Pattern pattern = u74.a;
                        String replaceAll = u74.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            ad6Var.e = replaceAll;
                            ad6Var.a = 3;
                            i2 = t6f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = t6f.c(i2, charSequence.length(), charSequence);
                int a = v3f.a(c2, charSequence);
                if (a != -1) {
                    ad6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = t6f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        ad6Var.i = true;
                        sb.setLength(0);
                    }
                    ad6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = t6f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    ad6Var.a = 1;
                } else {
                    ad6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        ad6Var.g = charAt;
                    } else if (charAt == '(') {
                        ad6Var.g = ')';
                    }
                    if (ad6Var.g != 0) {
                        ad6Var.a = 5;
                        ad6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            ad6Var.h.append('\n');
                        }
                    } else {
                        ad6Var.a();
                        ad6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = v3f.d(charSequence, i2, ad6Var.g);
                if (b != -1) {
                    ad6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        ad6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = t6f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            ad6Var.i = true;
                            ad6Var.a();
                            sb.setLength(0);
                            ad6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                ad6Var.a = 6;
                return;
            }
        }
    }

    @Override // y1
    public final boolean c() {
        return true;
    }

    @Override // y1
    public final void d() {
        if (this.b.b.length() == 0) {
            this.a.g();
        }
    }

    @Override // y1
    public final rl0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(dw5 dw5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            dw5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final cn2 h(ms3 ms3Var) {
        if (ms3Var.h) {
            return null;
        }
        return cn2.a(ms3Var.b);
    }
}
