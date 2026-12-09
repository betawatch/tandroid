// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class p4e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return yxa.j(new yxa(str, list));
        }
        jh6.j("applicationId cannot be null");
        return null;
    }
}
