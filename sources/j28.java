// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class j28 extends y1 {
    public final i28 a = new i28();
    public final n96 b = new n96();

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
        n96 n96Var = this.b;
        StringBuilder sb = n96Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = yo8.F(n96Var.a);
            if (F == 0) {
                int c = b1f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    n96Var.a = 2;
                    n96Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        n96Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = iye.b(i2, charSequence);
                if (b != -1) {
                    n96Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        n96Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && n96Var.d.length() <= 999) {
                        String sb2 = n96Var.d.toString();
                        Pattern pattern = c64.a;
                        String replaceAll = c64.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            n96Var.e = replaceAll;
                            n96Var.a = 3;
                            i2 = b1f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = b1f.c(i2, charSequence.length(), charSequence);
                int a = iye.a(c2, charSequence);
                if (a != -1) {
                    n96Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = b1f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        n96Var.i = true;
                        sb.setLength(0);
                    }
                    n96Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = b1f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    n96Var.a = 1;
                } else {
                    n96Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        n96Var.g = charAt;
                    } else if (charAt == '(') {
                        n96Var.g = ')';
                    }
                    if (n96Var.g != 0) {
                        n96Var.a = 5;
                        n96Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            n96Var.h.append('\n');
                        }
                    } else {
                        n96Var.a();
                        n96Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = iye.d(charSequence, i2, n96Var.g);
                if (b != -1) {
                    n96Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        n96Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = b1f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            n96Var.i = true;
                            n96Var.a();
                            sb.setLength(0);
                            n96Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                n96Var.a = 6;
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
    public final sk0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(ts5 ts5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            ts5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final tl2 h(uq3 uq3Var) {
        if (uq3Var.h) {
            return null;
        }
        return tl2.a(uq3Var.b);
    }
}
