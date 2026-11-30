// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class p48 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(ry0 ry0Var, String str) {
        bw2 parent = ry0Var.getParent();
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
