// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class o6e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return hza.k(new hza(str, list));
        }
        ji6.j("applicationId cannot be null");
        return null;
    }
}
