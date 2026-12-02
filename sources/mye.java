// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class mye {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        f2e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(wve.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, cu4 cu4Var) {
        return list instanceof RandomAccess ? new kb6(list, cu4Var) : new lb6(list, cu4Var);
    }
}
