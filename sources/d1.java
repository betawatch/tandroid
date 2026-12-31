// default package

import android.os.Looper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class d1 implements oq4 {
    public final Thread c;
    public final ud d;
    public volatile boolean e;
    public volatile int f;
    public int g;
    public volatile boolean i;
    public final Object a = new Object();
    public volatile int h = -1;
    public final c1 b = new c1(this, Looper.getMainLooper(), (byte) 0);

    public d1(ud udVar) {
        this.d = udVar;
        ht htVar = ht.f;
        this.e = htVar.a > 0;
        htVar.d.add(this);
        Thread thread = new Thread(new b1(this, (byte) 0), "ANRDetector");
        this.c = thread;
        thread.start();
    }

    @Override // oq4
    public final void a() {
        synchronized (this.a) {
            this.f++;
            this.e = false;
        }
        this.b.removeMessages(1);
        this.c.interrupt();
    }

    @Override // oq4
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
