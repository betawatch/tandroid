// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class j88 extends y1 {
    public final i88 a = new i88();
    public final od6 b = new od6();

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
        od6 od6Var = this.b;
        StringBuilder sb = od6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = vu8.F(od6Var.a);
            if (F == 0) {
                int c = aaf.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    od6Var.a = 2;
                    od6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        od6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = c7f.b(i2, charSequence);
                if (b != -1) {
                    od6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        od6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && od6Var.d.length() <= 999) {
                        String sb2 = od6Var.d.toString();
                        Pattern pattern = r74.a;
                        String replaceAll = r74.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            od6Var.e = replaceAll;
                            od6Var.a = 3;
                            i2 = aaf.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = aaf.c(i2, charSequence.length(), charSequence);
                int a = c7f.a(c2, charSequence);
                if (a != -1) {
                    od6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = aaf.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        od6Var.i = true;
                        sb.setLength(0);
                    }
                    od6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = aaf.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    od6Var.a = 1;
                } else {
                    od6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        od6Var.g = charAt;
                    } else if (charAt == '(') {
                        od6Var.g = ')';
                    }
                    if (od6Var.g != 0) {
                        od6Var.a = 5;
                        od6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            od6Var.h.append('\n');
                        }
                    } else {
                        od6Var.a();
                        od6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = c7f.d(charSequence, i2, od6Var.g);
                if (b != -1) {
                    od6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        od6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = aaf.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            od6Var.i = true;
                            od6Var.a();
                            sb.setLength(0);
                            od6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                od6Var.a = 6;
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
    public final ql0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(pw5 pw5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            pw5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final an2 h(ps3 ps3Var) {
        if (ps3Var.h) {
            return null;
        }
        return an2.a(ps3Var.b);
    }
}
