// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class f98 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(zz0 zz0Var, String str) {
        xx2 parent = zz0Var.getParent();
        ArrayList arrayList = ((hi0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zz0 zz0Var2 = (zz0) obj;
            if (zz0Var2.getType().equals(zz0Var.getType())) {
                if (zz0Var2 == zz0Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", zz0Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof zz0 ? a((zz0) parent, concat) : concat;
    }
}
