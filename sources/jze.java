// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
