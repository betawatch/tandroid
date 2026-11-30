// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class i38 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(ry0 ry0Var, String str) {
        zv2 parent = ry0Var.getParent();
        ArrayList arrayList = ((zg0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ry0 ry0Var2 = (ry0) obj;
            if (ry0Var2.getType().equals(ry0Var.getType())) {
                if (ry0Var2 == ry0Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", ry0Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof ry0 ? a((ry0) parent, concat) : concat;
    }
}
