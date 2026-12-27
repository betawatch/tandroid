// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tlh extends wgh {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public tlh(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // wgh
    public final slh a(ylh ylhVar) {
        return (slh) this.d.getAndSet(ylhVar, slh.d);
    }

    @Override // wgh
    public final wlh b(ylh ylhVar) {
        return (wlh) this.c.getAndSet(ylhVar, wlh.c);
    }

    @Override // wgh
    public final void c(wlh wlhVar, wlh wlhVar2) {
        this.b.lazySet(wlhVar, wlhVar2);
    }

    @Override // wgh
    public final void d(wlh wlhVar, Thread thread) {
        this.a.lazySet(wlhVar, thread);
    }

    @Override // wgh
    public final boolean e(ylh ylhVar, slh slhVar, slh slhVar2) {
        return xgh.a(this.d, ylhVar, slhVar, slhVar2);
    }

    @Override // wgh
    public final boolean f(ylh ylhVar, Object obj, Object obj2) {
        return xgh.a(this.e, ylhVar, obj, obj2);
    }

    @Override // wgh
    public final boolean g(ylh ylhVar, wlh wlhVar, wlh wlhVar2) {
        return xgh.a(this.c, ylhVar, wlhVar, wlhVar2);
    }
}
