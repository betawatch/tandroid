// default package

import android.os.Looper;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class e1 implements hq4 {
    public final Thread c;
    public final jc d;
    public volatile boolean e;
    public volatile int f;
    public int g;
    public volatile boolean i;
    public final Object a = new Object();
    public volatile int h = -1;
    public final d1 b = new d1(this, Looper.getMainLooper(), (byte) 0);

    public e1(jc jcVar) {
        this.d = jcVar;
        byte b = 0;
        tr trVar = tr.f;
        this.e = trVar.a > 0;
        trVar.d.add(this);
        Thread thread = new Thread(new c1(this, b), "ANRDetector");
        this.c = thread;
        thread.start();
    }

    @Override // hq4
    public final void a() {
        synchronized (this.a) {
            this.f++;
            this.e = false;
        }
        this.b.removeMessages(1);
        this.c.interrupt();
    }

    @Override // hq4
    public final void b() {
        synchronized (this.a) {
            this.f++;
            this.e = true;
            this.i = false;
            this.a.notifyAll();
        }
        this.c.interrupt();
    }
}
