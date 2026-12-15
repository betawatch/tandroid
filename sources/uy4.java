// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class uy4 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            String str2 = pmc.a;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.a = parseInt;
            this.b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r0.apply(r6) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(lm7 lm7Var) {
        jm7 jm7Var;
        lm7Var.getClass();
        wu5 p = zu5.p();
        jm7[] jm7VarArr = lm7Var.a;
        int length = jm7VarArr.length;
        int i = 0;
        while (true) {
            jm7 jm7Var2 = null;
            if (i >= length) {
                break;
            }
            jm7 jm7Var3 = jm7VarArr[i];
            if (pp2.class.isAssignableFrom(jm7Var3.getClass())) {
                jm7 jm7Var4 = (jm7) pp2.class.cast(jm7Var3);
                if (((pp2) jm7Var4).c.equals("iTunSMPB")) {
                    jm7Var2 = jm7Var4;
                }
            }
            if (jm7Var2 != null) {
                p.c(jm7Var2);
            }
            i++;
        }
        xu5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((pp2) listIterator.next()).d)) {
                return;
            }
        }
        je3 je3Var = new je3((byte) 2);
        wu5 p2 = zu5.p();
        for (jm7 jm7Var5 : lm7Var.a) {
            if (ay5.class.isAssignableFrom(jm7Var5.getClass())) {
                jm7Var = (jm7) ay5.class.cast(jm7Var5);
            }
            jm7Var = null;
            if (jm7Var != null) {
                p2.c(jm7Var);
            }
        }
        xu5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((ay5) listIterator2.next()).d)) {
        }
    }
}
