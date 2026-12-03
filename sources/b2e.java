// default package

import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class b2e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return jpb.f(new jpb(str, list));
        }
        pf6.i("applicationId cannot be null");
        return null;
    }
}
