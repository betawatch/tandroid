// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class m68 extends y1 {
    public final l68 a = new l68();
    public final xc6 b = new xc6();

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
        xc6 xc6Var = this.b;
        StringBuilder sb = xc6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = zs8.F(xc6Var.a);
            if (F == 0) {
                int c = h6f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    xc6Var.a = 2;
                    xc6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        xc6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = j3f.b(i2, charSequence);
                if (b != -1) {
                    xc6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        xc6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && xc6Var.d.length() <= 999) {
                        String sb2 = xc6Var.d.toString();
                        Pattern pattern = r74.a;
                        String replaceAll = r74.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            xc6Var.e = replaceAll;
                            xc6Var.a = 3;
                            i2 = h6f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = h6f.c(i2, charSequence.length(), charSequence);
                int a = j3f.a(c2, charSequence);
                if (a != -1) {
                    xc6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = h6f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        xc6Var.i = true;
                        sb.setLength(0);
                    }
                    xc6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = h6f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    xc6Var.a = 1;
                } else {
                    xc6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        xc6Var.g = charAt;
                    } else if (charAt == '(') {
                        xc6Var.g = ')';
                    }
                    if (xc6Var.g != 0) {
                        xc6Var.a = 5;
                        xc6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            xc6Var.h.append('\n');
                        }
                    } else {
                        xc6Var.a();
                        xc6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = j3f.d(charSequence, i2, xc6Var.g);
                if (b != -1) {
                    xc6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        xc6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = h6f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            xc6Var.i = true;
                            xc6Var.a();
                            sb.setLength(0);
                            xc6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                xc6Var.a = 6;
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
    public final void g(aw5 aw5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            aw5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final cn2 h(js3 js3Var) {
        if (js3Var.h) {
            return null;
        }
        return cn2.a(js3Var.b);
    }
}
