// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lx4 {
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
            String str2 = gic.a;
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
    public final void b(zj7 zj7Var) {
        xj7 xj7Var;
        zj7Var.getClass();
        fs5 p = is5.p();
        xj7[] xj7VarArr = zj7Var.a;
        int length = xj7VarArr.length;
        int i = 0;
        while (true) {
            xj7 xj7Var2 = null;
            if (i >= length) {
                break;
            }
            xj7 xj7Var3 = xj7VarArr[i];
            if (to2.class.isAssignableFrom(xj7Var3.getClass())) {
                xj7 xj7Var4 = (xj7) to2.class.cast(xj7Var3);
                if (((to2) xj7Var4).c.equals("iTunSMPB")) {
                    xj7Var2 = xj7Var4;
                }
            }
            if (xj7Var2 != null) {
                p.c(xj7Var2);
            }
            i++;
        }
        gs5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((to2) listIterator.next()).d)) {
                return;
            }
        }
        md3 md3Var = new md3((byte) 2);
        fs5 p2 = is5.p();
        for (xj7 xj7Var5 : zj7Var.a) {
            if (kv5.class.isAssignableFrom(xj7Var5.getClass())) {
                xj7Var = (xj7) kv5.class.cast(xj7Var5);
            }
            xj7Var = null;
            if (xj7Var != null) {
                p2.c(xj7Var);
            }
        }
        gs5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((kv5) listIterator2.next()).d)) {
        }
    }
}
