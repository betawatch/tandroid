// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class k68 {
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
