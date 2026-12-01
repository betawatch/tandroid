// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lgd {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public lgd(o00 o00Var) {
        this.e = o00Var.a;
        long currentTimeMillis = System.currentTimeMillis();
        this.a = currentTimeMillis;
        this.b = currentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
