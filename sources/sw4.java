// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sw4 {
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
            String str2 = jhc.a;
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
    public final void b(gj7 gj7Var) {
        ej7 ej7Var;
        gj7Var.getClass();
        mr5 p = pr5.p();
        ej7[] ej7VarArr = gj7Var.a;
        int length = ej7VarArr.length;
        int i = 0;
        while (true) {
            ej7 ej7Var2 = null;
            if (i >= length) {
                break;
            }
            ej7 ej7Var3 = ej7VarArr[i];
            if (go2.class.isAssignableFrom(ej7Var3.getClass())) {
                ej7 ej7Var4 = (ej7) go2.class.cast(ej7Var3);
                if (((go2) ej7Var4).c.equals("iTunSMPB")) {
                    ej7Var2 = ej7Var4;
                }
            }
            if (ej7Var2 != null) {
                p.c(ej7Var2);
            }
            i++;
        }
        nr5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((go2) listIterator.next()).d)) {
                return;
            }
        }
        tc3 tc3Var = new tc3((byte) 2);
        mr5 p2 = pr5.p();
        for (ej7 ej7Var5 : gj7Var.a) {
            if (ru5.class.isAssignableFrom(ej7Var5.getClass())) {
                ej7Var = (ej7) ru5.class.cast(ej7Var5);
            }
            ej7Var = null;
            if (ej7Var != null) {
                p2.c(ej7Var);
            }
        }
        nr5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((ru5) listIterator2.next()).d)) {
        }
    }
}
