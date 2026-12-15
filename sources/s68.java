// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class s68 extends y1 {
    public final r68 a = new r68();
    public final cd6 b = new cd6();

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
        cd6 cd6Var = this.b;
        StringBuilder sb = cd6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = ft8.F(cd6Var.a);
            if (F == 0) {
                int c = v6f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    cd6Var.a = 2;
                    cd6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        cd6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = x3f.b(i2, charSequence);
                if (b != -1) {
                    cd6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        cd6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && cd6Var.d.length() <= 999) {
                        String sb2 = cd6Var.d.toString();
                        Pattern pattern = u74.a;
                        String replaceAll = u74.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            cd6Var.e = replaceAll;
                            cd6Var.a = 3;
                            i2 = v6f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = v6f.c(i2, charSequence.length(), charSequence);
                int a = x3f.a(c2, charSequence);
                if (a != -1) {
                    cd6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = v6f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        cd6Var.i = true;
                        sb.setLength(0);
                    }
                    cd6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = v6f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    cd6Var.a = 1;
                } else {
                    cd6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        cd6Var.g = charAt;
                    } else if (charAt == '(') {
                        cd6Var.g = ')';
                    }
                    if (cd6Var.g != 0) {
                        cd6Var.a = 5;
                        cd6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            cd6Var.h.append('\n');
                        }
                    } else {
                        cd6Var.a();
                        cd6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = x3f.d(charSequence, i2, cd6Var.g);
                if (b != -1) {
                    cd6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        cd6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = v6f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            cd6Var.i = true;
                            cd6Var.a();
                            sb.setLength(0);
                            cd6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                cd6Var.a = 6;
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
    public final void g(fw5 fw5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            fw5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final cn2 h(ms3 ms3Var) {
        if (ms3Var.h) {
            return null;
        }
        return cn2.a(ms3Var.b);
    }
}
