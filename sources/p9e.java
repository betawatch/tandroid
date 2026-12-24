// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class p9e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return awb.e(new awb(str, list));
        }
        vi6.i("applicationId cannot be null");
        return null;
    }
}
