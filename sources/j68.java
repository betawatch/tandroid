// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class j68 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(oz0 oz0Var, String str) {
        nx2 parent = oz0Var.getParent();
        ArrayList arrayList = ((wh0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            oz0 oz0Var2 = (oz0) obj;
            if (oz0Var2.getType().equals(oz0Var.getType())) {
                if (oz0Var2 == oz0Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", oz0Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof oz0 ? a((oz0) parent, concat) : concat;
    }
}
