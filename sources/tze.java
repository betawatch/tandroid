// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tze extends pef {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public tze(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // pef
    public final void a(bdf bdfVar, bdf bdfVar2) {
        this.b.lazySet(bdfVar, bdfVar2);
    }

    @Override // pef
    public final void b(bdf bdfVar, Thread thread) {
        this.a.lazySet(bdfVar, thread);
    }

    @Override // pef
    public final boolean c(bif bifVar, ipe ipeVar, ipe ipeVar2) {
        return fgf.a(this.d, bifVar, ipeVar, ipeVar2);
    }

    @Override // pef
    public final boolean d(bif bifVar, Object obj, Object obj2) {
        return fgf.a(this.e, bifVar, obj, obj2);
    }

    @Override // pef
    public final boolean e(bif bifVar, bdf bdfVar, bdf bdfVar2) {
        return fgf.a(this.c, bifVar, bdfVar, bdfVar2);
    }
}
