// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class b2e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return ipb.f(new ipb(str, list));
        }
        nf6.i("applicationId cannot be null");
        return null;
    }
}
