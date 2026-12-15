// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class a6e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return jgc.s(new jgc(str, list));
        }
        ei6.j("applicationId cannot be null");
        return null;
    }
}
