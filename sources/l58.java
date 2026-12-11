// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class l58 extends y1 {
    public final k58 a = new k58();
    public final bc6 b = new bc6();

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
        bc6 bc6Var = this.b;
        StringBuilder sb = bc6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = zr8.F(bc6Var.a);
            if (F == 0) {
                int c = n4f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    bc6Var.a = 2;
                    bc6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        bc6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = p1f.b(i2, charSequence);
                if (b != -1) {
                    bc6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        bc6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && bc6Var.d.length() <= 999) {
                        String sb2 = bc6Var.d.toString();
                        Pattern pattern = d74.a;
                        String replaceAll = d74.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            bc6Var.e = replaceAll;
                            bc6Var.a = 3;
                            i2 = n4f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = n4f.c(i2, charSequence.length(), charSequence);
                int a = p1f.a(c2, charSequence);
                if (a != -1) {
                    bc6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = n4f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        bc6Var.i = true;
                        sb.setLength(0);
                    }
                    bc6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = n4f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    bc6Var.a = 1;
                } else {
                    bc6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        bc6Var.g = charAt;
                    } else if (charAt == '(') {
                        bc6Var.g = ')';
                    }
                    if (bc6Var.g != 0) {
                        bc6Var.a = 5;
                        bc6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            bc6Var.h.append('\n');
                        }
                    } else {
                        bc6Var.a();
                        bc6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = p1f.d(charSequence, i2, bc6Var.g);
                if (b != -1) {
                    bc6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        bc6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = n4f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            bc6Var.i = true;
                            bc6Var.a();
                            sb.setLength(0);
                            bc6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                bc6Var.a = 6;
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
    public final void g(fv5 fv5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            fv5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final qm2 h(vr3 vr3Var) {
        if (vr3Var.h) {
            return null;
        }
        return qm2.a(vr3Var.b);
    }
}
