// default package

import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
