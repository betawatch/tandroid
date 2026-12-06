// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class e1f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        z4e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(oye.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, kv4 kv4Var) {
        return list instanceof RandomAccess ? new uc6(list, kv4Var) : new vc6(list, kv4Var);
    }
}
