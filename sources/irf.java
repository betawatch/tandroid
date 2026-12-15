// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class irf extends lkf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public irf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // lkf
    public final hrf a(nrf nrfVar) {
        return (hrf) this.d.getAndSet(nrfVar, hrf.d);
    }

    @Override // lkf
    public final lrf b(nrf nrfVar) {
        return (lrf) this.c.getAndSet(nrfVar, lrf.c);
    }

    @Override // lkf
    public final void c(lrf lrfVar, lrf lrfVar2) {
        this.b.lazySet(lrfVar, lrfVar2);
    }

    @Override // lkf
    public final void d(lrf lrfVar, Thread thread) {
        this.a.lazySet(lrfVar, thread);
    }

    @Override // lkf
    public final boolean e(nrf nrfVar, hrf hrfVar, hrf hrfVar2) {
        return dlf.b(this.d, nrfVar, hrfVar, hrfVar2);
    }

    @Override // lkf
    public final boolean f(nrf nrfVar, Object obj, Object obj2) {
        return dlf.b(this.e, nrfVar, obj, obj2);
    }

    @Override // lkf
    public final boolean g(nrf nrfVar, lrf lrfVar, lrf lrfVar2) {
        return dlf.b(this.c, nrfVar, lrfVar, lrfVar2);
    }
}
