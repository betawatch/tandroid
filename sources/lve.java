// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class lve {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        xyd.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(vse.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, bt4 bt4Var) {
        return list instanceof RandomAccess ? new j96(list, bt4Var) : new k96(list, bt4Var);
    }
}
