// default package

import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e1 implements gs4 {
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
        ts tsVar = ts.f;
        this.e = tsVar.a > 0;
        tsVar.d.add(this);
        Thread thread = new Thread(new c1(this, (byte) 0), "ANRDetector");
        this.c = thread;
        thread.start();
    }

    @Override // gs4
    public final void a() {
        synchronized (this.a) {
            this.f++;
            this.e = false;
        }
        this.b.removeMessages(1);
        this.c.interrupt();
    }

    @Override // gs4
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
