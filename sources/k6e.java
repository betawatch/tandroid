// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k6e {
    public static final k6e b;
    public static final k6e c;
    public final CancellationException a;

    static {
        if (bif.d) {
            c = null;
            b = null;
        } else {
            c = new k6e(null);
            b = new k6e(null);
        }
    }

    public k6e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
