// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class by4 {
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
            String str2 = dkc.a;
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
    public final void b(rk7 rk7Var) {
        pk7 pk7Var;
        rk7Var.getClass();
        vs5 p = ys5.p();
        pk7[] pk7VarArr = rk7Var.a;
        int length = pk7VarArr.length;
        int i = 0;
        while (true) {
            pk7 pk7Var2 = null;
            if (i >= length) {
                break;
            }
            pk7 pk7Var3 = pk7VarArr[i];
            if (yo2.class.isAssignableFrom(pk7Var3.getClass())) {
                pk7 pk7Var4 = (pk7) yo2.class.cast(pk7Var3);
                if (((yo2) pk7Var4).c.equals("iTunSMPB")) {
                    pk7Var2 = pk7Var4;
                }
            }
            if (pk7Var2 != null) {
                p.c(pk7Var2);
            }
            i++;
        }
        ws5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((yo2) listIterator.next()).d)) {
                return;
            }
        }
        sd3 sd3Var = new sd3((byte) 2);
        vs5 p2 = ys5.p();
        for (pk7 pk7Var5 : rk7Var.a) {
            if (zv5.class.isAssignableFrom(pk7Var5.getClass())) {
                pk7Var = (pk7) zv5.class.cast(pk7Var5);
            }
            pk7Var = null;
            if (pk7Var != null) {
                p2.c(pk7Var);
            }
        }
        ws5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((zv5) listIterator2.next()).d)) {
        }
    }
}
