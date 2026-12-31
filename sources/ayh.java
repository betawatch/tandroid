// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ayh {
    public static volatile ayh a;
    public static volatile ayh b;
    public static final ayh c;

    static {
        ayh ayhVar = new ayh();
        Map map = Collections.EMPTY_MAP;
        c = ayhVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (ayh.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
