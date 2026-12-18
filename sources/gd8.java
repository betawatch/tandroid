// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gd8 extends x1 {
    public final fd8 a = new fd8();
    public final gi6 b = new gi6();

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
        gi6 gi6Var = this.b;
        StringBuilder sb = gi6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = wz8.F(gi6Var.a);
            if (F == 0) {
                int c = phf.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    gi6Var.a = 2;
                    gi6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        gi6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = oef.b(i2, charSequence);
                if (b != -1) {
                    gi6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        gi6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && gi6Var.d.length() <= 999) {
                        String sb2 = gi6Var.d.toString();
                        Pattern pattern = pa4.a;
                        String replaceAll = pa4.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            gi6Var.e = replaceAll;
                            gi6Var.a = 3;
                            i2 = phf.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = phf.c(i2, charSequence.length(), charSequence);
                int a = oef.a(c2, charSequence);
                if (a != -1) {
                    gi6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = phf.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        gi6Var.i = true;
                        sb.setLength(0);
                    }
                    gi6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = phf.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    gi6Var.a = 1;
                } else {
                    gi6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        gi6Var.g = charAt;
                    } else if (charAt == '(') {
                        gi6Var.g = ')';
                    }
                    if (gi6Var.g != 0) {
                        gi6Var.a = 5;
                        gi6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            gi6Var.h.append('\n');
                        }
                    } else {
                        gi6Var.a();
                        gi6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = oef.d(charSequence, i2, gi6Var.g);
                if (b != -1) {
                    gi6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        gi6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = phf.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            gi6Var.i = true;
                            gi6Var.a();
                            sb.setLength(0);
                            gi6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                gi6Var.a = 6;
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
    public final hm0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(a16 a16Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            a16Var.a(sb.toString(), this.a);
        }
    }

    @Override // x1
    public final fo2 h(bv3 bv3Var) {
        if (bv3Var.h) {
            return null;
        }
        return fo2.a(bv3Var.b);
    }
}
