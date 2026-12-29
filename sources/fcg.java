// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fcg {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public fcg(z10 z10Var) {
        this.e = z10Var.a;
        long currentTimeMillis = System.currentTimeMillis();
        this.a = currentTimeMillis;
        this.b = currentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
