// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class u5f extends pkf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public u5f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // pkf
    public final void a(bjf bjfVar, bjf bjfVar2) {
        this.b.lazySet(bjfVar, bjfVar2);
    }

    @Override // pkf
    public final void b(bjf bjfVar, Thread thread) {
        this.a.lazySet(bjfVar, thread);
    }

    @Override // pkf
    public final boolean c(bof bofVar, ive iveVar, ive iveVar2) {
        return fmf.a(this.d, bofVar, iveVar, iveVar2);
    }

    @Override // pkf
    public final boolean d(bof bofVar, Object obj, Object obj2) {
        return fmf.a(this.e, bofVar, obj, obj2);
    }

    @Override // pkf
    public final boolean e(bof bofVar, bjf bjfVar, bjf bjfVar2) {
        return fmf.a(this.c, bofVar, bjfVar, bjfVar2);
    }
}
