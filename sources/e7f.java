// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class e7f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        uae.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(o4f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, kw4 kw4Var) {
        return list instanceof RandomAccess ? new lf6(list, kw4Var) : new mf6(list, kw4Var);
    }
}
