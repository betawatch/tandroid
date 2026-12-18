// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ow6 {
    public int a;
    public int b;
    public long c;
    public volatile String g;
    public boolean e = true;
    public final CountDownLatch f = new CountDownLatch(1);
    public int d = 32768;

    public ow6(int i) {
        this.b = i;
        this.a = i;
        this.c = i << 15;
    }
}
