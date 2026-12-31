// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e48 extends x1 {
    public final d48 a = new d48();
    public final u96 b = new u96();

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
        u96 u96Var = this.b;
        StringBuilder sb = u96Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = qp8.F(u96Var.a);
            if (F == 0) {
                int c = z5i.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    u96Var.a = 2;
                    u96Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        u96Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = v2i.b(i2, charSequence);
                if (b != -1) {
                    u96Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        u96Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && u96Var.d.length() <= 999) {
                        String sb2 = u96Var.d.toString();
                        Pattern pattern = a64.a;
                        String replaceAll = a64.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            u96Var.e = replaceAll;
                            u96Var.a = 3;
                            i2 = z5i.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = z5i.c(i2, charSequence.length(), charSequence);
                int a = v2i.a(c2, charSequence);
                if (a != -1) {
                    u96Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = z5i.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        u96Var.i = true;
                        sb.setLength(0);
                    }
                    u96Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = z5i.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    u96Var.a = 1;
                } else {
                    u96Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        u96Var.g = charAt;
                    } else if (charAt == '(') {
                        u96Var.g = ')';
                    }
                    if (u96Var.g != 0) {
                        u96Var.a = 5;
                        u96Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            u96Var.h.append('\n');
                        }
                    } else {
                        u96Var.a();
                        u96Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = v2i.d(charSequence, i2, u96Var.g);
                if (b != -1) {
                    u96Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        u96Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = z5i.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            u96Var.i = true;
                            u96Var.a();
                            sb.setLength(0);
                            u96Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                u96Var.a = 6;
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
    public final cm0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(bt5 bt5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            bt5Var.a(sb.toString(), this.a);
        }
    }

    @Override // x1
    public final yk2 h(mr3 mr3Var) {
        if (mr3Var.h) {
            return null;
        }
        return yk2.a(mr3Var.b);
    }
}
