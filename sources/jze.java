// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class jze {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        e3e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(twe.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, vu4 vu4Var) {
        return list instanceof RandomAccess ? new dc6(list, vu4Var) : new ec6(list, vu4Var);
    }
}
