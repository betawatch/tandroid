// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class bi8 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(h11 h11Var, String str) {
        g03 parent = h11Var.getParent();
        ArrayList arrayList = ((rj0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            h11 h11Var2 = (h11) obj;
            if (h11Var2.getType().equals(h11Var.getType())) {
                if (h11Var2 == h11Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", h11Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof h11 ? a((h11) parent, concat) : concat;
    }
}
