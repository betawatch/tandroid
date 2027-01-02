// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o18 extends x1 {
    public final n18 a = new n18();
    public final r76 b = new r76();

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
        r76 r76Var = this.b;
        StringBuilder sb = r76Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = qm8.F(r76Var.a);
            if (F == 0) {
                int c = l6i.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    r76Var.a = 2;
                    r76Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        r76Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = v2i.b(i2, charSequence);
                if (b != -1) {
                    r76Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        r76Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && r76Var.d.length() <= 999) {
                        String sb2 = r76Var.d.toString();
                        Pattern pattern = j44.a;
                        String replaceAll = j44.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            r76Var.e = replaceAll;
                            r76Var.a = 3;
                            i2 = l6i.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = l6i.c(i2, charSequence.length(), charSequence);
                int a = v2i.a(c2, charSequence);
                if (a != -1) {
                    r76Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = l6i.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        r76Var.i = true;
                        sb.setLength(0);
                    }
                    r76Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = l6i.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    r76Var.a = 1;
                } else {
                    r76Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        r76Var.g = charAt;
                    } else if (charAt == '(') {
                        r76Var.g = ')';
                    }
                    if (r76Var.g != 0) {
                        r76Var.a = 5;
                        r76Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            r76Var.h.append('\n');
                        }
                    } else {
                        r76Var.a();
                        r76Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = v2i.d(charSequence, i2, r76Var.g);
                if (b != -1) {
                    r76Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        r76Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = l6i.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            r76Var.i = true;
                            r76Var.a();
                            sb.setLength(0);
                            r76Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                r76Var.a = 6;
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
    public final zl0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(dr5 dr5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            dr5Var.a(sb.toString(), this.a);
        }
    }

    @Override // x1
    public final ck2 h(cq3 cq3Var) {
        if (cq3Var.h) {
            return null;
        }
        return ck2.a(cq3Var.b);
    }
}
