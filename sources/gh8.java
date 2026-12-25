// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class gh8 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(m11 m11Var, String str) {
        m03 parent = m11Var.getParent();
        ArrayList arrayList = ((uj0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            m11 m11Var2 = (m11) obj;
            if (m11Var2.getType().equals(m11Var.getType())) {
                if (m11Var2 == m11Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", m11Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof m11 ? a((m11) parent, concat) : concat;
    }
}
