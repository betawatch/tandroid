// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j2f extends ghf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public j2f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // ghf
    public final void a(qff qffVar, qff qffVar2) {
        this.b.lazySet(qffVar, qffVar2);
    }

    @Override // ghf
    public final void b(qff qffVar, Thread thread) {
        this.a.lazySet(qffVar, thread);
    }

    @Override // ghf
    public final boolean c(qkf qkfVar, yre yreVar, yre yreVar2) {
        return ajf.a(this.d, qkfVar, yreVar, yreVar2);
    }

    @Override // ghf
    public final boolean d(qkf qkfVar, Object obj, Object obj2) {
        return ajf.a(this.e, qkfVar, obj, obj2);
    }

    @Override // ghf
    public final boolean e(qkf qkfVar, qff qffVar, qff qffVar2) {
        return ajf.a(this.c, qkfVar, qffVar, qffVar2);
    }
}
