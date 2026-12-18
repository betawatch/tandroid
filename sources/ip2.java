// default package

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ip2 {
    public static List a(Object obj) {
        List singletonList = Collections.singletonList(obj);
        singletonList.getClass();
        return singletonList;
    }

    public static List b(Object... objArr) {
        if (objArr.length <= 0) {
            return r84.a;
        }
        List asList = Arrays.asList(objArr);
        asList.getClass();
        return asList;
    }
}
