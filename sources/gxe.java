// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class gxe {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        x0e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(que.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, gt4 gt4Var) {
        return list instanceof RandomAccess ? new ma6(list, gt4Var) : new na6(list, gt4Var);
    }
}
