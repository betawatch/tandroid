// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class krf extends nkf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public krf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // nkf
    public final jrf a(prf prfVar) {
        return (jrf) this.d.getAndSet(prfVar, jrf.d);
    }

    @Override // nkf
    public final nrf b(prf prfVar) {
        return (nrf) this.c.getAndSet(prfVar, nrf.c);
    }

    @Override // nkf
    public final void c(nrf nrfVar, nrf nrfVar2) {
        this.b.lazySet(nrfVar, nrfVar2);
    }

    @Override // nkf
    public final void d(nrf nrfVar, Thread thread) {
        this.a.lazySet(nrfVar, thread);
    }

    @Override // nkf
    public final boolean e(prf prfVar, jrf jrfVar, jrf jrfVar2) {
        return flf.b(this.d, prfVar, jrfVar, jrfVar2);
    }

    @Override // nkf
    public final boolean f(prf prfVar, Object obj, Object obj2) {
        return flf.b(this.e, prfVar, obj, obj2);
    }

    @Override // nkf
    public final boolean g(prf prfVar, nrf nrfVar, nrf nrfVar2) {
        return flf.b(this.c, prfVar, nrfVar, nrfVar2);
    }
}
