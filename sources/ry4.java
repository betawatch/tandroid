// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ry4 {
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
            String str2 = gmc.a;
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
    public final void b(hm7 hm7Var) {
        fm7 fm7Var;
        hm7Var.getClass();
        tu5 p = wu5.p();
        fm7[] fm7VarArr = hm7Var.a;
        int length = fm7VarArr.length;
        int i = 0;
        while (true) {
            fm7 fm7Var2 = null;
            if (i >= length) {
                break;
            }
            fm7 fm7Var3 = fm7VarArr[i];
            if (pp2.class.isAssignableFrom(fm7Var3.getClass())) {
                fm7 fm7Var4 = (fm7) pp2.class.cast(fm7Var3);
                if (((pp2) fm7Var4).c.equals("iTunSMPB")) {
                    fm7Var2 = fm7Var4;
                }
            }
            if (fm7Var2 != null) {
                p.c(fm7Var2);
            }
            i++;
        }
        uu5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((pp2) listIterator.next()).d)) {
                return;
            }
        }
        je3 je3Var = new je3((byte) 2);
        tu5 p2 = wu5.p();
        for (fm7 fm7Var5 : hm7Var.a) {
            if (xx5.class.isAssignableFrom(fm7Var5.getClass())) {
                fm7Var = (fm7) xx5.class.cast(fm7Var5);
            }
            fm7Var = null;
            if (fm7Var != null) {
                p2.c(fm7Var);
            }
        }
        uu5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((xx5) listIterator2.next()).d)) {
        }
    }
}
