// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class smh {
    public static volatile smh a;
    public static volatile smh b;
    public static final smh c;

    static {
        smh smhVar = new smh();
        Map map = Collections.EMPTY_MAP;
        c = smhVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (smh.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
