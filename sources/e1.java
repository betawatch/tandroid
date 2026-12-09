// default package

import android.os.Looper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e1 implements sr4 {
    public final Thread c;
    public final vc d;
    public volatile boolean e;
    public volatile int f;
    public int g;
    public volatile boolean i;
    public final Object a = new Object();
    public volatile int h = -1;
    public final d1 b = new d1(this, Looper.getMainLooper(), (byte) 0);

    public e1(vc vcVar) {
        this.d = vcVar;
        ss ssVar = ss.f;
        this.e = ssVar.a > 0;
        ssVar.d.add(this);
        Thread thread = new Thread(new c1(this, (byte) 0), "ANRDetector");
        this.c = thread;
        thread.start();
    }

    @Override // sr4
    public final void a() {
        synchronized (this.a) {
            this.f++;
            this.e = false;
        }
        this.b.removeMessages(1);
        this.c.interrupt();
    }

    @Override // sr4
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
