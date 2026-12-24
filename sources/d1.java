// default package

import android.os.Looper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d1 implements gx4 {
    public final Thread c;
    public final wd d;
    public volatile boolean e;
    public volatile int f;
    public int g;
    public volatile boolean i;
    public final Object a = new Object();
    public volatile int h = -1;
    public final c1 b = new c1(this, Looper.getMainLooper(), (byte) 0);

    public d1(wd wdVar) {
        this.d = wdVar;
        vt vtVar = vt.f;
        this.e = vtVar.a > 0;
        vtVar.d.add(this);
        Thread thread = new Thread(new b1(this, (byte) 0), "ANRDetector");
        this.c = thread;
        thread.start();
    }

    @Override // gx4
    public final void a() {
        synchronized (this.a) {
            this.f++;
            this.e = false;
        }
        this.b.removeMessages(1);
        this.c.interrupt();
    }

    @Override // gx4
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
