// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class a38 extends y1 {
    public final z28 a = new z28();
    public final ha6 b = new ha6();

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
        ha6 ha6Var = this.b;
        StringBuilder sb = ha6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = op8.F(ha6Var.a);
            if (F == 0) {
                int c = a2f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    ha6Var.a = 2;
                    ha6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        ha6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = hze.b(i2, charSequence);
                if (b != -1) {
                    ha6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        ha6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && ha6Var.d.length() <= 999) {
                        String sb2 = ha6Var.d.toString();
                        Pattern pattern = w64.a;
                        String replaceAll = w64.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            ha6Var.e = replaceAll;
                            ha6Var.a = 3;
                            i2 = a2f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = a2f.c(i2, charSequence.length(), charSequence);
                int a = hze.a(c2, charSequence);
                if (a != -1) {
                    ha6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = a2f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        ha6Var.i = true;
                        sb.setLength(0);
                    }
                    ha6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = a2f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    ha6Var.a = 1;
                } else {
                    ha6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        ha6Var.g = charAt;
                    } else if (charAt == '(') {
                        ha6Var.g = ')';
                    }
                    if (ha6Var.g != 0) {
                        ha6Var.a = 5;
                        ha6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            ha6Var.h.append('\n');
                        }
                    } else {
                        ha6Var.a();
                        ha6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = hze.d(charSequence, i2, ha6Var.g);
                if (b != -1) {
                    ha6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        ha6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = a2f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            ha6Var.i = true;
                            ha6Var.a();
                            sb.setLength(0);
                            ha6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                ha6Var.a = 6;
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
    public final el0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(nt5 nt5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            nt5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final hm2 h(nr3 nr3Var) {
        if (nr3Var.h) {
            return null;
        }
        return hm2.a(nr3Var.b);
    }
}
