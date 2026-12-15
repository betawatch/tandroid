// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class o3f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        i7e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(v0f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, aw4 aw4Var) {
        return list instanceof RandomAccess ? new ue6(list, aw4Var) : new ve6(list, aw4Var);
    }
}
