// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class u58 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(cz0 cz0Var, String str) {
        uw2 parent = cz0Var.getParent();
        ArrayList arrayList = ((jh0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cz0 cz0Var2 = (cz0) obj;
            if (cz0Var2.getType().equals(cz0Var.getType())) {
                if (cz0Var2 == cz0Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", cz0Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof cz0 ? a((cz0) parent, concat) : concat;
    }
}
