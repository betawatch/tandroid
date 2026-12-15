// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class c4f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        w7e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(j1f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, fw4 fw4Var) {
        return list instanceof RandomAccess ? new ze6(list, fw4Var) : new af6(list, fw4Var);
    }
}
