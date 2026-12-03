// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class khd {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public khd(c10 c10Var) {
        this.e = c10Var.a;
        long currentTimeMillis = System.currentTimeMillis();
        this.a = currentTimeMillis;
        this.b = currentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
