// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lhd {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public lhd(b10 b10Var) {
        this.e = b10Var.a;
        long currentTimeMillis = System.currentTimeMillis();
        this.a = currentTimeMillis;
        this.b = currentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
