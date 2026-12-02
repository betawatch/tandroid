// default package

import android.os.Looper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
