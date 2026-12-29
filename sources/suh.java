// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class suh {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        seh.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(xsh.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, hx4 hx4Var) {
        return list instanceof RandomAccess ? new ff6(list, hx4Var) : new gf6(list, hx4Var);
    }
}
