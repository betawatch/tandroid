// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mqh {
    public static volatile mqh a;
    public static volatile mqh b;
    public static final mqh c;

    static {
        mqh mqhVar = new mqh();
        Map map = Collections.EMPTY_MAP;
        c = mqhVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (mqh.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
