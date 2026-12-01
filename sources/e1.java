// default package

import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class e1 implements iq4 {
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

    @Override // iq4
    public final void a() {
        synchronized (this.a) {
            this.f++;
            this.e = false;
        }
        this.b.removeMessages(1);
        this.c.interrupt();
    }

    @Override // iq4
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
