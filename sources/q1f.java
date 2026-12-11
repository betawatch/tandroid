// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class q1f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        l5e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(aze.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, nv4 nv4Var) {
        return list instanceof RandomAccess ? new yd6(list, nv4Var) : new zd6(list, nv4Var);
    }
}
