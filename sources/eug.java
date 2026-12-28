// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class eug {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return ck9.s(new ck9(str, list));
        }
        ji6.l("applicationId cannot be null");
        return null;
    }
}
