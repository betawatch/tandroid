// default package

import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class q48 {
    static {
        Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");
    }

    public static String a(qz0 qz0Var, String str) {
        bv2 parent = qz0Var.getParent();
        ArrayList arrayList = ((ri0) parent).b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qz0 qz0Var2 = (qz0) obj;
            if (qz0Var2.getType().equals(qz0Var.getType())) {
                if (qz0Var2 == qz0Var) {
                    break;
                }
                i++;
            }
        }
        String concat = String.format("/%s[%d]", qz0Var.getType(), Integer.valueOf(i)).concat(str);
        return parent instanceof qz0 ? a((qz0) parent, concat) : concat;
    }
}
