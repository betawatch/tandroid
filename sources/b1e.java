// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class b1e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return whb.s(new whb(str, list));
        }
        ue6.j("applicationId cannot be null");
        return null;
    }
}
