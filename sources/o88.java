// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o88 extends x1 {
    public final n88 a = new n88();
    public final id6 b = new id6();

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
        id6 id6Var = this.b;
        StringBuilder sb = id6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = nu8.F(id6Var.a);
            if (F == 0) {
                int c = cyh.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    id6Var.a = 2;
                    id6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        id6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = ruh.b(i2, charSequence);
                if (b != -1) {
                    id6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        id6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && id6Var.d.length() <= 999) {
                        String sb2 = id6Var.d.toString();
                        Pattern pattern = b84.a;
                        String replaceAll = b84.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            id6Var.e = replaceAll;
                            id6Var.a = 3;
                            i2 = cyh.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = cyh.c(i2, charSequence.length(), charSequence);
                int a = ruh.a(c2, charSequence);
                if (a != -1) {
                    id6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = cyh.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        id6Var.i = true;
                        sb.setLength(0);
                    }
                    id6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = cyh.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    id6Var.a = 1;
                } else {
                    id6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        id6Var.g = charAt;
                    } else if (charAt == '(') {
                        id6Var.g = ')';
                    }
                    if (id6Var.g != 0) {
                        id6Var.a = 5;
                        id6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            id6Var.h.append('\n');
                        }
                    } else {
                        id6Var.a();
                        id6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = ruh.d(charSequence, i2, id6Var.g);
                if (b != -1) {
                    id6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        id6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = cyh.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            id6Var.i = true;
                            id6Var.a();
                            sb.setLength(0);
                            id6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                id6Var.a = 6;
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
    public final im0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(lw5 lw5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            lw5Var.a(sb.toString(), this.a);
        }
    }

    @Override // x1
    public final lm2 h(ct3 ct3Var) {
        if (ct3Var.h) {
            return null;
        }
        return lm2.a(ct3Var.b);
    }
}
