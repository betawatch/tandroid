// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class i48 extends y1 {
    public final h48 a = new h48();
    public final sa6 b = new sa6();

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
        sa6 sa6Var = this.b;
        StringBuilder sb = sa6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = xq8.F(sa6Var.a);
            if (F == 0) {
                int c = v3f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    sa6Var.a = 2;
                    sa6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        sa6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = x0f.b(i2, charSequence);
                if (b != -1) {
                    sa6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        sa6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && sa6Var.d.length() <= 999) {
                        String sb2 = sa6Var.d.toString();
                        Pattern pattern = w64.a;
                        String replaceAll = w64.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            sa6Var.e = replaceAll;
                            sa6Var.a = 3;
                            i2 = v3f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = v3f.c(i2, charSequence.length(), charSequence);
                int a = x0f.a(c2, charSequence);
                if (a != -1) {
                    sa6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = v3f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        sa6Var.i = true;
                        sb.setLength(0);
                    }
                    sa6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = v3f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    sa6Var.a = 1;
                } else {
                    sa6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        sa6Var.g = charAt;
                    } else if (charAt == '(') {
                        sa6Var.g = ')';
                    }
                    if (sa6Var.g != 0) {
                        sa6Var.a = 5;
                        sa6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            sa6Var.h.append('\n');
                        }
                    } else {
                        sa6Var.a();
                        sa6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = x0f.d(charSequence, i2, sa6Var.g);
                if (b != -1) {
                    sa6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        sa6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = v3f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            sa6Var.i = true;
                            sa6Var.a();
                            sb.setLength(0);
                            sa6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                sa6Var.a = 6;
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
    public final void g(vt5 vt5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            vt5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final hm2 h(pr3 pr3Var) {
        if (pr3Var.h) {
            return null;
        }
        return hm2.a(pr3Var.b);
    }
}
