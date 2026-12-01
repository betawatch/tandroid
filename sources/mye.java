// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class mye {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        f2e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(wve.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, cu4 cu4Var) {
        return list instanceof RandomAccess ? new kb6(list, cu4Var) : new lb6(list, cu4Var);
    }
}
