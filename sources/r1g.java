// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class r1g {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return y4b.g(new y4b(str, list));
        }
        no6.j("applicationId cannot be null");
        return null;
    }
}
