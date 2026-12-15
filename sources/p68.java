// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class p68 extends y1 {
    public final o68 a = new o68();
    public final zc6 b = new zc6();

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
        zc6 zc6Var = this.b;
        StringBuilder sb = zc6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = ct8.F(zc6Var.a);
            if (F == 0) {
                int c = r6f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    zc6Var.a = 2;
                    zc6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        zc6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = t3f.b(i2, charSequence);
                if (b != -1) {
                    zc6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        zc6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && zc6Var.d.length() <= 999) {
                        String sb2 = zc6Var.d.toString();
                        Pattern pattern = t74.a;
                        String replaceAll = t74.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            zc6Var.e = replaceAll;
                            zc6Var.a = 3;
                            i2 = r6f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = r6f.c(i2, charSequence.length(), charSequence);
                int a = t3f.a(c2, charSequence);
                if (a != -1) {
                    zc6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = r6f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        zc6Var.i = true;
                        sb.setLength(0);
                    }
                    zc6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = r6f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    zc6Var.a = 1;
                } else {
                    zc6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        zc6Var.g = charAt;
                    } else if (charAt == '(') {
                        zc6Var.g = ')';
                    }
                    if (zc6Var.g != 0) {
                        zc6Var.a = 5;
                        zc6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            zc6Var.h.append('\n');
                        }
                    } else {
                        zc6Var.a();
                        zc6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = t3f.d(charSequence, i2, zc6Var.g);
                if (b != -1) {
                    zc6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        zc6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = r6f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            zc6Var.i = true;
                            zc6Var.a();
                            sb.setLength(0);
                            zc6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                zc6Var.a = 6;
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
    public final void g(cw5 cw5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            cw5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final cn2 h(ls3 ls3Var) {
        if (ls3Var.h) {
            return null;
        }
        return cn2.a(ls3Var.b);
    }
}
