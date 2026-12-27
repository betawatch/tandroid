// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class v35 {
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
            String str2 = ufe.a;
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
    public final void b(ys7 ys7Var) {
        ws7 ws7Var;
        ys7Var.getClass();
        p06 p = r06.p();
        ws7[] ws7VarArr = ys7Var.a;
        int length = ws7VarArr.length;
        int i = 0;
        while (true) {
            ws7 ws7Var2 = null;
            if (i >= length) {
                break;
            }
            ws7 ws7Var3 = ws7VarArr[i];
            if (nr2.class.isAssignableFrom(ws7Var3.getClass())) {
                ws7 ws7Var4 = (ws7) nr2.class.cast(ws7Var3);
                if (((nr2) ws7Var4).c.equals("iTunSMPB")) {
                    ws7Var2 = ws7Var4;
                }
            }
            if (ws7Var2 != null) {
                p.c(ws7Var2);
            }
            i++;
        }
        uv4 listIterator = p.g().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((nr2) listIterator.next()).d)) {
                return;
            }
        }
        r20 r20Var = new r20((byte) 5);
        p06 p2 = r06.p();
        for (ws7 ws7Var5 : ys7Var.a) {
            if (c46.class.isAssignableFrom(ws7Var5.getClass())) {
                ws7Var = (ws7) c46.class.cast(ws7Var5);
            }
            ws7Var = null;
            if (ws7Var != null) {
                p2.c(ws7Var);
            }
        }
        uv4 listIterator2 = p2.g().listIterator(0);
        while (listIterator2.hasNext() && !a(((c46) listIterator2.next()).d)) {
        }
    }
}
