// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qd8 extends x1 {
    public final pd8 a = new pd8();
    public final hj6 b = new hj6();

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fe, code lost:
    
        if (r3 != r4) goto L55;
     */
    @Override // x1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(CharSequence charSequence) {
        int b;
        int i;
        hj6 hj6Var = this.b;
        StringBuilder sb = hj6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = g09.F(hj6Var.a);
            if (F == 0) {
                int c = x1h.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    hj6Var.a = 2;
                    hj6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        hj6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = uyg.b(i2, charSequence);
                if (b != -1) {
                    hj6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        hj6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && hj6Var.d.length() <= 999) {
                        String sb2 = hj6Var.d.toString();
                        Pattern pattern = pb4.a;
                        String replaceAll = pb4.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            hj6Var.e = replaceAll;
                            hj6Var.a = 3;
                            i2 = x1h.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = x1h.c(i2, charSequence.length(), charSequence);
                int a = uyg.a(c2, charSequence);
                if (a != -1) {
                    hj6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = x1h.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        hj6Var.i = true;
                        sb.setLength(0);
                    }
                    hj6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = x1h.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    hj6Var.a = 1;
                } else {
                    hj6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        hj6Var.g = charAt;
                    } else if (charAt == '(') {
                        hj6Var.g = ')';
                    }
                    if (hj6Var.g != 0) {
                        hj6Var.a = 5;
                        hj6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            hj6Var.h.append('\n');
                        }
                    } else {
                        hj6Var.a();
                        hj6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = uyg.d(charSequence, i2, hj6Var.g);
                if (b != -1) {
                    hj6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        hj6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = x1h.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            hj6Var.i = true;
                            hj6Var.a();
                            sb.setLength(0);
                            hj6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                hj6Var.a = 6;
                return;
            }
        }
    }

    @Override // x1
    public final boolean c() {
        return true;
    }

    @Override // x1
    public final void d() {
        if (this.b.b.length() == 0) {
            this.a.g();
        }
    }

    @Override // x1
    public final en0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(x16 x16Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            x16Var.a(sb.toString(), this.a);
        }
    }

    @Override // x1
    public final yo2 h(bw3 bw3Var) {
        if (bw3Var.h) {
            return null;
        }
        return yo2.a(bw3Var.b);
    }
}
