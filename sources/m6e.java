// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class m6e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return fza.k(new fza(str, list));
        }
        hi6.j("applicationId cannot be null");
        return null;
    }
}
