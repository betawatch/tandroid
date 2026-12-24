// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
