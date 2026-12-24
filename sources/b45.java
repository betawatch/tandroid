// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b45 {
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
            String str2 = ayc.a;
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
    public final void b(qt7 qt7Var) {
        ot7 ot7Var;
        qt7Var.getClass();
        z06 p = b16.p();
        ot7[] ot7VarArr = qt7Var.a;
        int length = ot7VarArr.length;
        int i = 0;
        while (true) {
            ot7 ot7Var2 = null;
            if (i >= length) {
                break;
            }
            ot7 ot7Var3 = ot7VarArr[i];
            if (wr2.class.isAssignableFrom(ot7Var3.getClass())) {
                ot7 ot7Var4 = (ot7) wr2.class.cast(ot7Var3);
                if (((wr2) ot7Var4).c.equals("iTunSMPB")) {
                    ot7Var2 = ot7Var4;
                }
            }
            if (ot7Var2 != null) {
                p.c(ot7Var2);
            }
            i++;
        }
        bw4 listIterator = p.g().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((wr2) listIterator.next()).d)) {
                return;
            }
        }
        t20 t20Var = new t20((byte) 5);
        z06 p2 = b16.p();
        for (ot7 ot7Var5 : qt7Var.a) {
            if (m46.class.isAssignableFrom(ot7Var5.getClass())) {
                ot7Var = (ot7) m46.class.cast(ot7Var5);
            }
            ot7Var = null;
            if (ot7Var != null) {
                p2.c(ot7Var);
            }
        }
        bw4 listIterator2 = p2.g().listIterator(0);
        while (listIterator2.hasNext() && !a(((m46) listIterator2.next()).d)) {
        }
    }
}
