// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
