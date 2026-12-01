// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class lye {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        e2e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(vve.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, du4 du4Var) {
        return list instanceof RandomAccess ? new kb6(list, du4Var) : new lb6(list, du4Var);
    }
}
