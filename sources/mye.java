// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
