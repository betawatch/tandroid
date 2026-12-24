// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class az4 {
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
            String str2 = spc.a;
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
    public final void b(pn7 pn7Var) {
        nn7 nn7Var;
        pn7Var.getClass();
        iv5 p = lv5.p();
        nn7[] nn7VarArr = pn7Var.a;
        int length = nn7VarArr.length;
        int i = 0;
        while (true) {
            nn7 nn7Var2 = null;
            if (i >= length) {
                break;
            }
            nn7 nn7Var3 = nn7VarArr[i];
            if (np2.class.isAssignableFrom(nn7Var3.getClass())) {
                nn7 nn7Var4 = (nn7) np2.class.cast(nn7Var3);
                if (((np2) nn7Var4).c.equals("iTunSMPB")) {
                    nn7Var2 = nn7Var4;
                }
            }
            if (nn7Var2 != null) {
                p.c(nn7Var2);
            }
            i++;
        }
        jv5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((np2) listIterator.next()).d)) {
                return;
            }
        }
        ee3 ee3Var = new ee3((byte) 2);
        iv5 p2 = lv5.p();
        for (nn7 nn7Var5 : pn7Var.a) {
            if (ny5.class.isAssignableFrom(nn7Var5.getClass())) {
                nn7Var = (nn7) ny5.class.cast(nn7Var5);
            }
            nn7Var = null;
            if (nn7Var != null) {
                p2.c(nn7Var);
            }
        }
        jv5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((ny5) listIterator2.next()).d)) {
        }
    }
}
