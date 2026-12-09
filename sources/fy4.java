// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fy4 {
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
            String str2 = wkc.a;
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
    public final void b(xl7 xl7Var) {
        vl7 vl7Var;
        xl7Var.getClass();
        zt5 p = cu5.p();
        vl7[] vl7VarArr = xl7Var.a;
        int length = vl7VarArr.length;
        int i = 0;
        while (true) {
            vl7 vl7Var2 = null;
            if (i >= length) {
                break;
            }
            vl7 vl7Var3 = vl7VarArr[i];
            if (dp2.class.isAssignableFrom(vl7Var3.getClass())) {
                vl7 vl7Var4 = (vl7) dp2.class.cast(vl7Var3);
                if (((dp2) vl7Var4).c.equals("iTunSMPB")) {
                    vl7Var2 = vl7Var4;
                }
            }
            if (vl7Var2 != null) {
                p.c(vl7Var2);
            }
            i++;
        }
        au5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((dp2) listIterator.next()).d)) {
                return;
            }
        }
        xd3 xd3Var = new xd3((byte) 2);
        zt5 p2 = cu5.p();
        for (vl7 vl7Var5 : xl7Var.a) {
            if (dx5.class.isAssignableFrom(vl7Var5.getClass())) {
                vl7Var = (vl7) dx5.class.cast(vl7Var5);
            }
            vl7Var = null;
            if (vl7Var != null) {
                p2.c(vl7Var);
            }
        }
        au5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((dx5) listIterator2.next()).d)) {
        }
    }
}
