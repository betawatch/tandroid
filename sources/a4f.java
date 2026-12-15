// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class a4f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        u7e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(h1f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, dw4 dw4Var) {
        return list instanceof RandomAccess ? new xe6(list, dw4Var) : new ye6(list, dw4Var);
    }
}
