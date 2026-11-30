// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class av4 {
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
            String str2 = xec.a;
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
    public final void b(ch7 ch7Var) {
        ah7 ah7Var;
        ch7Var.getClass();
        lp5 p = op5.p();
        ah7[] ah7VarArr = ch7Var.a;
        int length = ah7VarArr.length;
        int i = 0;
        while (true) {
            ah7 ah7Var2 = null;
            if (i >= length) {
                break;
            }
            ah7 ah7Var3 = ah7VarArr[i];
            if (nn2.class.isAssignableFrom(ah7Var3.getClass())) {
                ah7 ah7Var4 = (ah7) nn2.class.cast(ah7Var3);
                if (((nn2) ah7Var4).c.equals("iTunSMPB")) {
                    ah7Var2 = ah7Var4;
                }
            }
            if (ah7Var2 != null) {
                p.c(ah7Var2);
            }
            i++;
        }
        mp5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((nn2) listIterator.next()).d)) {
                return;
            }
        }
        wb3 wb3Var = new wb3((byte) 2);
        lp5 p2 = op5.p();
        for (ah7 ah7Var5 : ch7Var.a) {
            if (qs5.class.isAssignableFrom(ah7Var5.getClass())) {
                ah7Var = (ah7) qs5.class.cast(ah7Var5);
            }
            ah7Var = null;
            if (ah7Var != null) {
                p2.c(ah7Var);
            }
        }
        mp5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((qs5) listIterator2.next()).d)) {
        }
    }
}
