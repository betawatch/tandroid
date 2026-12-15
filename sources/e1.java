// default package

import android.os.Looper;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class e1 implements ds4 {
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

    @Override // ds4
    public final void a() {
        synchronized (this.a) {
            this.f++;
            this.e = false;
        }
        this.b.removeMessages(1);
        this.c.interrupt();
    }

    @Override // ds4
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
