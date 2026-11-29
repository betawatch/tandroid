// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rse {
    public static volatile rse a;
    public static volatile rse b;
    public static final rse c;

    static {
        rse rseVar = new rse();
        Map map = Collections.EMPTY_MAP;
        c = rseVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (rse.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
