// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class mx4 {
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
            String str2 = hic.a;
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
    public final void b(ak7 ak7Var) {
        yj7 yj7Var;
        ak7Var.getClass();
        gs5 p = js5.p();
        yj7[] yj7VarArr = ak7Var.a;
        int length = yj7VarArr.length;
        int i = 0;
        while (true) {
            yj7 yj7Var2 = null;
            if (i >= length) {
                break;
            }
            yj7 yj7Var3 = yj7VarArr[i];
            if (to2.class.isAssignableFrom(yj7Var3.getClass())) {
                yj7 yj7Var4 = (yj7) to2.class.cast(yj7Var3);
                if (((to2) yj7Var4).c.equals("iTunSMPB")) {
                    yj7Var2 = yj7Var4;
                }
            }
            if (yj7Var2 != null) {
                p.c(yj7Var2);
            }
            i++;
        }
        hs5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((to2) listIterator.next()).d)) {
                return;
            }
        }
        md3 md3Var = new md3((byte) 2);
        gs5 p2 = js5.p();
        for (yj7 yj7Var5 : ak7Var.a) {
            if (lv5.class.isAssignableFrom(yj7Var5.getClass())) {
                yj7Var = (yj7) lv5.class.cast(yj7Var5);
            }
            yj7Var = null;
            if (yj7Var != null) {
                p2.c(yj7Var);
            }
        }
        hs5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((lv5) listIterator2.next()).d)) {
        }
    }
}
