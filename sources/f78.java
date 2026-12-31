// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class f78 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(vz0 vz0Var, String str) {
        zv2 parent = vz0Var.getParent();
        ArrayList arrayList = ((si0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vz0 vz0Var2 = (vz0) obj;
            if (vz0Var2.getType().equals(vz0Var.getType())) {
                if (vz0Var2 == vz0Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", vz0Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof vz0 ? a((vz0) parent, concat) : concat;
    }
}
