// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dm6 {
    public int a;
    public int b;
    public long c;
    public volatile String g;
    public boolean e = true;
    public final CountDownLatch f = new CountDownLatch(1);
    public int d = 32768;

    public dm6(int i) {
        this.b = i;
        this.a = i;
        this.c = i << 15;
    }
}
