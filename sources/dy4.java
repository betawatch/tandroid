// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dy4 {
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
            String str2 = nkc.a;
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
    public final void b(kl7 kl7Var) {
        il7 il7Var;
        kl7Var.getClass();
        yt5 p = bu5.p();
        il7[] il7VarArr = kl7Var.a;
        int length = il7VarArr.length;
        int i = 0;
        while (true) {
            il7 il7Var2 = null;
            if (i >= length) {
                break;
            }
            il7 il7Var3 = il7VarArr[i];
            if (dp2.class.isAssignableFrom(il7Var3.getClass())) {
                il7 il7Var4 = (il7) dp2.class.cast(il7Var3);
                if (((dp2) il7Var4).c.equals("iTunSMPB")) {
                    il7Var2 = il7Var4;
                }
            }
            if (il7Var2 != null) {
                p.c(il7Var2);
            }
            i++;
        }
        zt5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((dp2) listIterator.next()).d)) {
                return;
            }
        }
        vd3 vd3Var = new vd3((byte) 2);
        yt5 p2 = bu5.p();
        for (il7 il7Var5 : kl7Var.a) {
            if (bx5.class.isAssignableFrom(il7Var5.getClass())) {
                il7Var = (il7) bx5.class.cast(il7Var5);
            }
            il7Var = null;
            if (il7Var != null) {
                p2.c(il7Var);
            }
        }
        zt5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((bx5) listIterator2.next()).d)) {
        }
    }
}
