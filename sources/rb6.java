// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rb6 extends d03 implements og3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(rb6.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = cy.a.objectFieldOffset(rb6.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ og3 c;
    public final d03 d;
    public final int e;
    public final el6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public rb6(d03 d03Var, int i) {
        og3 og3Var = d03Var instanceof og3 ? (og3) d03Var : null;
        this.c = og3Var == null ? rd3.a : og3Var;
        this.d = d03Var;
        this.e = i;
        this.f = new el6();
        this.h = new Object();
    }

    @Override // og3
    public final hs3 a(long j, p5c p5cVar, a03 a03Var) {
        return this.c.a(j, p5cVar, a03Var);
    }

    @Override // og3
    public final void b(long j, gc1 gc1Var) {
        this.c.b(j, gc1Var);
    }

    @Override // d03
    public final void d(a03 a03Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = cy.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable g = g();
                if (g != null) {
                    this.d.d(this, new y4e((Object) this, (Object) g, false, (byte) 6));
                }
            }
        }
    }

    public final Runnable g() {
        while (true) {
            Runnable runnable = (Runnable) this.f.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.h) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // d03
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
