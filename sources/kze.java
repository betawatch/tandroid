// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
