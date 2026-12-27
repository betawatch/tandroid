// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qe8 extends x1 {
    public final pe8 a = new pe8();
    public final jj6 b = new jj6();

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
        jj6 jj6Var = this.b;
        StringBuilder sb = jj6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = g19.F(jj6Var.a);
            if (F == 0) {
                int c = j3h.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    jj6Var.a = 2;
                    jj6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        jj6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = i0h.b(i2, charSequence);
                if (b != -1) {
                    jj6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        jj6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && jj6Var.d.length() <= 999) {
                        String sb2 = jj6Var.d.toString();
                        Pattern pattern = qb4.a;
                        String replaceAll = qb4.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            jj6Var.e = replaceAll;
                            jj6Var.a = 3;
                            i2 = j3h.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = j3h.c(i2, charSequence.length(), charSequence);
                int a = i0h.a(c2, charSequence);
                if (a != -1) {
                    jj6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = j3h.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        jj6Var.i = true;
                        sb.setLength(0);
                    }
                    jj6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = j3h.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    jj6Var.a = 1;
                } else {
                    jj6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        jj6Var.g = charAt;
                    } else if (charAt == '(') {
                        jj6Var.g = ')';
                    }
                    if (jj6Var.g != 0) {
                        jj6Var.a = 5;
                        jj6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            jj6Var.h.append('\n');
                        }
                    } else {
                        jj6Var.a();
                        jj6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = i0h.d(charSequence, i2, jj6Var.g);
                if (b != -1) {
                    jj6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        jj6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = j3h.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            jj6Var.i = true;
                            jj6Var.a();
                            sb.setLength(0);
                            jj6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                jj6Var.a = 6;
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
    public final void g(z16 z16Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            z16Var.a(sb.toString(), this.a);
        }
    }

    @Override // x1
    public final zo2 h(cw3 cw3Var) {
        if (cw3Var.h) {
            return null;
        }
        return zo2.a(cw3Var.b);
    }
}
