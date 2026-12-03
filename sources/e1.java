// default package

import android.os.Looper;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class e1 implements br4 {
    public final Thread c;
    public final rc d;
    public volatile boolean e;
    public volatile int f;
    public int g;
    public volatile boolean i;
    public final Object a = new Object();
    public volatile int h = -1;
    public final d1 b = new d1(this, Looper.getMainLooper(), (byte) 0);

    public e1(rc rcVar) {
        this.d = rcVar;
        byte b = 0;
        gs gsVar = gs.f;
        this.e = gsVar.a > 0;
        gsVar.d.add(this);
        Thread thread = new Thread(new c1(this, b), "ANRDetector");
        this.c = thread;
        thread.start();
    }

    @Override // br4
    public final void a() {
        synchronized (this.a) {
            this.f++;
            this.e = false;
        }
        this.b.removeMessages(1);
        this.c.interrupt();
    }

    @Override // br4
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
