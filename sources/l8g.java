// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l8g {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public l8g(z10 z10Var) {
        this.e = z10Var.a;
        long currentTimeMillis = System.currentTimeMillis();
        this.a = currentTimeMillis;
        this.b = currentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
