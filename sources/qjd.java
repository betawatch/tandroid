// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qjd {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public qjd(l10 l10Var) {
        this.e = l10Var.a;
        long currentTimeMillis = System.currentTimeMillis();
        this.a = currentTimeMillis;
        this.b = currentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
