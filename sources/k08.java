// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class k08 extends y1 {
    public final j08 a = new j08();
    public final h86 b = new h86();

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
        h86 h86Var = this.b;
        StringBuilder sb = h86Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = um8.F(h86Var.a);
            if (F == 0) {
                int c = qye.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    h86Var.a = 2;
                    h86Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        h86Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = xve.b(i2, charSequence);
                if (b != -1) {
                    h86Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        h86Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && h86Var.d.length() <= 999) {
                        String sb2 = h86Var.d.toString();
                        Pattern pattern = z54.a;
                        String replaceAll = z54.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            h86Var.e = replaceAll;
                            h86Var.a = 3;
                            i2 = qye.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = qye.c(i2, charSequence.length(), charSequence);
                int a = xve.a(c2, charSequence);
                if (a != -1) {
                    h86Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = qye.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        h86Var.i = true;
                        sb.setLength(0);
                    }
                    h86Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = qye.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    h86Var.a = 1;
                } else {
                    h86Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        h86Var.g = charAt;
                    } else if (charAt == '(') {
                        h86Var.g = ')';
                    }
                    if (h86Var.g != 0) {
                        h86Var.a = 5;
                        h86Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            h86Var.h.append('\n');
                        }
                    } else {
                        h86Var.a();
                        h86Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = xve.d(charSequence, i2, h86Var.g);
                if (b != -1) {
                    h86Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        h86Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = qye.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            h86Var.i = true;
                            h86Var.a();
                            sb.setLength(0);
                            h86Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                h86Var.a = 6;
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
    public final hl0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(or5 or5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            or5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final xl2 h(tq3 tq3Var) {
        if (tq3Var.h) {
            return null;
        }
        return xl2.a(tq3Var.b);
    }
}
