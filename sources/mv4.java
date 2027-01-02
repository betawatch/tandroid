// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mv4 {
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
            String str2 = ojf.a;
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
    public final void b(tg7 tg7Var) {
        rg7 rg7Var;
        tg7Var.getClass();
        vp5 p = xp5.p();
        rg7[] rg7VarArr = tg7Var.a;
        int length = rg7VarArr.length;
        int i = 0;
        while (true) {
            rg7 rg7Var2 = null;
            if (i >= length) {
                break;
            }
            rg7 rg7Var3 = rg7VarArr[i];
            if (qm2.class.isAssignableFrom(rg7Var3.getClass())) {
                rg7 rg7Var4 = (rg7) qm2.class.cast(rg7Var3);
                if (((qm2) rg7Var4).c.equals("iTunSMPB")) {
                    rg7Var2 = rg7Var4;
                }
            }
            if (rg7Var2 != null) {
                p.c(rg7Var2);
            }
            i++;
        }
        sn4 listIterator = p.g().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((qm2) listIterator.next()).d)) {
                return;
            }
        }
        w10 w10Var = new w10((byte) 5);
        vp5 p2 = xp5.p();
        for (rg7 rg7Var5 : tg7Var.a) {
            if (it5.class.isAssignableFrom(rg7Var5.getClass())) {
                rg7Var = (rg7) it5.class.cast(rg7Var5);
            }
            rg7Var = null;
            if (rg7Var != null) {
                p2.c(rg7Var);
            }
        }
        sn4 listIterator2 = p2.g().listIterator(0);
        while (listIterator2.hasNext() && !a(((it5) listIterator2.next()).d)) {
        }
    }
}
