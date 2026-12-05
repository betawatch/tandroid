// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class a1f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        u4e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(kye.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, fv4 fv4Var) {
        return list instanceof RandomAccess ? new pc6(list, fv4Var) : new qc6(list, fv4Var);
    }
}
