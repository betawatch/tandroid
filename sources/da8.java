// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class da8 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(zz0 zz0Var, String str) {
        gy2 parent = zz0Var.getParent();
        ArrayList arrayList = ((ii0) parent).b;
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
