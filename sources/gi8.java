// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class gi8 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(n11 n11Var, String str) {
        o03 parent = n11Var.getParent();
        ArrayList arrayList = ((uj0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            n11 n11Var2 = (n11) obj;
            if (n11Var2.getType().equals(n11Var.getType())) {
                if (n11Var2 == n11Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", n11Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof n11 ? a((n11) parent, concat) : concat;
    }
}
