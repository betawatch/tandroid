// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class jze {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        e3e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(twe.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, xu4 xu4Var) {
        return list instanceof RandomAccess ? new fc6(list, xu4Var) : new gc6(list, xu4Var);
    }
}
