// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f18 extends y1 {
    public final e18 a = new e18();
    public final p86 b = new p86();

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
        p86 p86Var = this.b;
        StringBuilder sb = p86Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = tn8.F(p86Var.a);
            if (F == 0) {
                int c = yze.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    p86Var.a = 2;
                    p86Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        p86Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = fxe.b(i2, charSequence);
                if (b != -1) {
                    p86Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        p86Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && p86Var.d.length() <= 999) {
                        String sb2 = p86Var.d.toString();
                        Pattern pattern = g54.a;
                        String replaceAll = g54.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            p86Var.e = replaceAll;
                            p86Var.a = 3;
                            i2 = yze.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = yze.c(i2, charSequence.length(), charSequence);
                int a = fxe.a(c2, charSequence);
                if (a != -1) {
                    p86Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = yze.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        p86Var.i = true;
                        sb.setLength(0);
                    }
                    p86Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = yze.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    p86Var.a = 1;
                } else {
                    p86Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        p86Var.g = charAt;
                    } else if (charAt == '(') {
                        p86Var.g = ')';
                    }
                    if (p86Var.g != 0) {
                        p86Var.a = 5;
                        p86Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            p86Var.h.append('\n');
                        }
                    } else {
                        p86Var.a();
                        p86Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = fxe.d(charSequence, i2, p86Var.g);
                if (b != -1) {
                    p86Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        p86Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = yze.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            p86Var.i = true;
                            p86Var.a();
                            sb.setLength(0);
                            p86Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                p86Var.a = 6;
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
    public final hk0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(wr5 wr5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            wr5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final al2 h(zp3 zp3Var) {
        if (zp3Var.h) {
            return null;
        }
        return al2.a(zp3Var.b);
    }
}
