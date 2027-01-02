// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class txh {
    public static volatile txh a;
    public static volatile txh b;
    public static final txh c;

    static {
        txh txhVar = new txh();
        Map map = Collections.EMPTY_MAP;
        c = txhVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (txh.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
