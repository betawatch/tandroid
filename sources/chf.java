// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class chf {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        ime.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(oef.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, m15 m15Var) {
        return list instanceof RandomAccess ? new ml6(list, m15Var) : new nl6(list, m15Var);
    }
}
