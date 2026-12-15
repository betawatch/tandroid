// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class grf extends jkf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public grf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // jkf
    public final frf a(lrf lrfVar) {
        return (frf) this.d.getAndSet(lrfVar, frf.d);
    }

    @Override // jkf
    public final jrf b(lrf lrfVar) {
        return (jrf) this.c.getAndSet(lrfVar, jrf.c);
    }

    @Override // jkf
    public final void c(jrf jrfVar, jrf jrfVar2) {
        this.b.lazySet(jrfVar, jrfVar2);
    }

    @Override // jkf
    public final void d(jrf jrfVar, Thread thread) {
        this.a.lazySet(jrfVar, thread);
    }

    @Override // jkf
    public final boolean e(lrf lrfVar, frf frfVar, frf frfVar2) {
        return blf.b(this.d, lrfVar, frfVar, frfVar2);
    }

    @Override // jkf
    public final boolean f(lrf lrfVar, Object obj, Object obj2) {
        return blf.b(this.e, lrfVar, obj, obj2);
    }

    @Override // jkf
    public final boolean g(lrf lrfVar, jrf jrfVar, jrf jrfVar2) {
        return blf.b(this.c, lrfVar, jrfVar, jrfVar2);
    }
}
