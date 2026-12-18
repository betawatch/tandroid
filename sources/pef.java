// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class pef {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        sje.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(bcf.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, h05 h05Var) {
        return list instanceof RandomAccess ? new dk6(list, h05Var) : new ek6(list, h05Var);
    }
}
