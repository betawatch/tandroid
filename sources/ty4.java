// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ty4 {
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
            String str2 = nmc.a;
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
    public final void b(km7 km7Var) {
        im7 im7Var;
        km7Var.getClass();
        vu5 p = yu5.p();
        im7[] im7VarArr = km7Var.a;
        int length = im7VarArr.length;
        int i = 0;
        while (true) {
            im7 im7Var2 = null;
            if (i >= length) {
                break;
            }
            im7 im7Var3 = im7VarArr[i];
            if (pp2.class.isAssignableFrom(im7Var3.getClass())) {
                im7 im7Var4 = (im7) pp2.class.cast(im7Var3);
                if (((pp2) im7Var4).c.equals("iTunSMPB")) {
                    im7Var2 = im7Var4;
                }
            }
            if (im7Var2 != null) {
                p.c(im7Var2);
            }
            i++;
        }
        wu5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((pp2) listIterator.next()).d)) {
                return;
            }
        }
        je3 je3Var = new je3((byte) 2);
        vu5 p2 = yu5.p();
        for (im7 im7Var5 : km7Var.a) {
            if (zx5.class.isAssignableFrom(im7Var5.getClass())) {
                im7Var = (im7) zx5.class.cast(im7Var5);
            }
            im7Var = null;
            if (im7Var != null) {
                p2.c(im7Var);
            }
        }
        wu5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((zx5) listIterator2.next()).d)) {
        }
    }
}
