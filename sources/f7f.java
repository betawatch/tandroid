// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class f7f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        uae.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(p4f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, kw4 kw4Var) {
        return list instanceof RandomAccess ? new lf6(list, kw4Var) : new mf6(list, kw4Var);
    }
}
