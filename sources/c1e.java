// default package

import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
