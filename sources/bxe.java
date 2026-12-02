// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class bxe extends sbf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public bxe(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // sbf
    public final void a(haf hafVar, haf hafVar2) {
        this.b.lazySet(hafVar, hafVar2);
    }

    @Override // sbf
    public final void b(haf hafVar, Thread thread) {
        this.a.lazySet(hafVar, thread);
    }

    @Override // sbf
    public final boolean c(hff hffVar, pme pmeVar, pme pmeVar2) {
        return bdf.a(this.d, hffVar, pmeVar, pmeVar2);
    }

    @Override // sbf
    public final boolean d(hff hffVar, Object obj, Object obj2) {
        return bdf.a(this.e, hffVar, obj, obj2);
    }

    @Override // sbf
    public final boolean e(hff hffVar, haf hafVar, haf hafVar2) {
        return bdf.a(this.c, hffVar, hafVar, hafVar2);
    }
}
