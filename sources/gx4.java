// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gx4 {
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
            String str2 = pjf.a;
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
    public final void b(ij7 ij7Var) {
        gj7 gj7Var;
        ij7Var.getClass();
        tr5 p = vr5.p();
        gj7[] gj7VarArr = ij7Var.a;
        int length = gj7VarArr.length;
        int i = 0;
        while (true) {
            gj7 gj7Var2 = null;
            if (i >= length) {
                break;
            }
            gj7 gj7Var3 = gj7VarArr[i];
            if (mn2.class.isAssignableFrom(gj7Var3.getClass())) {
                gj7 gj7Var4 = (gj7) mn2.class.cast(gj7Var3);
                if (((mn2) gj7Var4).c.equals("iTunSMPB")) {
                    gj7Var2 = gj7Var4;
                }
            }
            if (gj7Var2 != null) {
                p.c(gj7Var2);
            }
            i++;
        }
        mp4 listIterator = p.g().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((mn2) listIterator.next()).d)) {
                return;
            }
        }
        x10 x10Var = new x10((byte) 5);
        tr5 p2 = vr5.p();
        for (gj7 gj7Var5 : ij7Var.a) {
            if (hv5.class.isAssignableFrom(gj7Var5.getClass())) {
                gj7Var = (gj7) hv5.class.cast(gj7Var5);
            }
            gj7Var = null;
            if (gj7Var != null) {
                p2.c(gj7Var);
            }
        }
        mp4 listIterator2 = p2.g().listIterator(0);
        while (listIterator2.hasNext() && !a(((hv5) listIterator2.next()).d)) {
        }
    }
}
