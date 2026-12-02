// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class kze {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        f3e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(uwe.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, wu4 wu4Var) {
        return list instanceof RandomAccess ? new ec6(list, wu4Var) : new fc6(list, wu4Var);
    }
}
