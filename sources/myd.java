// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class myd {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return ufb.s(new ufb(str, list));
        }
        no5.i("applicationId cannot be null");
        return null;
    }
}
