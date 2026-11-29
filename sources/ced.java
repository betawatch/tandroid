// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ced {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public ced(d10 d10Var) {
        this.e = d10Var.a;
        long currentTimeMillis = System.currentTimeMillis();
        this.a = currentTimeMillis;
        this.b = currentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
