// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bs6 {
    public int a;
    public int b;
    public long c;
    public volatile String g;
    public boolean e = true;
    public final CountDownLatch f = new CountDownLatch(1);
    public int d = 32768;

    public bs6(int i) {
        this.b = i;
        this.a = i;
        this.c = i << 15;
    }
}
