// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ug8 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(n01 n01Var, String str) {
        mz2 parent = n01Var.getParent();
        ArrayList arrayList = ((ui0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            n01 n01Var2 = (n01) obj;
            if (n01Var2.getType().equals(n01Var.getType())) {
                if (n01Var2 == n01Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", n01Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof n01 ? a((n01) parent, concat) : concat;
    }
}
