// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class a38 extends y1 {
    public final z28 a = new z28();
    public final ia6 b = new ia6();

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
        ia6 ia6Var = this.b;
        StringBuilder sb = ia6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = op8.F(ia6Var.a);
            if (F == 0) {
                int c = z1f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    ia6Var.a = 2;
                    ia6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        ia6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = gze.b(i2, charSequence);
                if (b != -1) {
                    ia6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        ia6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && ia6Var.d.length() <= 999) {
                        String sb2 = ia6Var.d.toString();
                        Pattern pattern = x64.a;
                        String replaceAll = x64.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            ia6Var.e = replaceAll;
                            ia6Var.a = 3;
                            i2 = z1f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = z1f.c(i2, charSequence.length(), charSequence);
                int a = gze.a(c2, charSequence);
                if (a != -1) {
                    ia6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = z1f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        ia6Var.i = true;
                        sb.setLength(0);
                    }
                    ia6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = z1f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    ia6Var.a = 1;
                } else {
                    ia6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        ia6Var.g = charAt;
                    } else if (charAt == '(') {
                        ia6Var.g = ')';
                    }
                    if (ia6Var.g != 0) {
                        ia6Var.a = 5;
                        ia6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            ia6Var.h.append('\n');
                        }
                    } else {
                        ia6Var.a();
                        ia6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = gze.d(charSequence, i2, ia6Var.g);
                if (b != -1) {
                    ia6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        ia6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = z1f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            ia6Var.i = true;
                            ia6Var.a();
                            sb.setLength(0);
                            ia6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                ia6Var.a = 6;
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
    public final fl0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(ot5 ot5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            ot5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final im2 h(or3 or3Var) {
        if (or3Var.h) {
            return null;
        }
        return im2.a(or3Var.b);
    }
}
