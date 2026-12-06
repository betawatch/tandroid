// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class txe {
    public static volatile txe a;
    public static volatile txe b;
    public static final txe c;

    static {
        txe txeVar = new txe();
        Map map = Collections.EMPTY_MAP;
        c = txeVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (txe.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
