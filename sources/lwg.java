// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lwg {
    public static volatile lwg a;
    public static volatile lwg b;
    public static final lwg c;

    static {
        lwg lwgVar = new lwg();
        Map map = Collections.EMPTY_MAP;
        c = lwgVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (lwg.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
