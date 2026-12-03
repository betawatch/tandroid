// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class k68 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(pz0 pz0Var, String str) {
        ox2 parent = pz0Var.getParent();
        ArrayList arrayList = ((xh0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            pz0 pz0Var2 = (pz0) obj;
            if (pz0Var2.getType().equals(pz0Var.getType())) {
                if (pz0Var2 == pz0Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", pz0Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof pz0 ? a((pz0) parent, concat) : concat;
    }
}
