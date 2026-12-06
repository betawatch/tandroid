// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class o48 extends y1 {
    public final n48 a = new n48();
    public final xa6 b = new xa6();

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
        xa6 xa6Var = this.b;
        StringBuilder sb = xa6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = er8.F(xa6Var.a);
            if (F == 0) {
                int c = z3f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    xa6Var.a = 2;
                    xa6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        xa6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = b1f.b(i2, charSequence);
                if (b != -1) {
                    xa6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        xa6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && xa6Var.d.length() <= 999) {
                        String sb2 = xa6Var.d.toString();
                        Pattern pattern = a74.a;
                        String replaceAll = a74.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            xa6Var.e = replaceAll;
                            xa6Var.a = 3;
                            i2 = z3f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = z3f.c(i2, charSequence.length(), charSequence);
                int a = b1f.a(c2, charSequence);
                if (a != -1) {
                    xa6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = z3f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        xa6Var.i = true;
                        sb.setLength(0);
                    }
                    xa6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = z3f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    xa6Var.a = 1;
                } else {
                    xa6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        xa6Var.g = charAt;
                    } else if (charAt == '(') {
                        xa6Var.g = ')';
                    }
                    if (xa6Var.g != 0) {
                        xa6Var.a = 5;
                        xa6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            xa6Var.h.append('\n');
                        }
                    } else {
                        xa6Var.a();
                        xa6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = b1f.d(charSequence, i2, xa6Var.g);
                if (b != -1) {
                    xa6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        xa6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = z3f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            xa6Var.i = true;
                            xa6Var.a();
                            sb.setLength(0);
                            xa6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                xa6Var.a = 6;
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
    public final ll0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(cu5 cu5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            cu5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final lm2 h(tr3 tr3Var) {
        if (tr3Var.h) {
            return null;
        }
        return lm2.a(tr3Var.b);
    }
}
