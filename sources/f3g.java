// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class f3g {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return x5b.g(new x5b(str, list));
        }
        po6.j("applicationId cannot be null");
        return null;
    }
}
