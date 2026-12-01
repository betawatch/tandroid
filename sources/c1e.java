// default package

import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class c1e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return xhb.s(new xhb(str, list));
        }
        te6.i("applicationId cannot be null");
        return null;
    }
}
