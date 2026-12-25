// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class uff {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        fle.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(hdf.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, k15 k15Var) {
        return list instanceof RandomAccess ? new kl6(list, k15Var) : new ll6(list, k15Var);
    }
}
