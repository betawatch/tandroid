// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class j0h {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        u5g.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(wxg.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, g15 g15Var) {
        return list instanceof RandomAccess ? new gl6(list, g15Var) : new hl6(list, g15Var);
    }
}
