// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class l2f extends ihf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public l2f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // ihf
    public final void a(sff sffVar, sff sffVar2) {
        this.b.lazySet(sffVar, sffVar2);
    }

    @Override // ihf
    public final void b(sff sffVar, Thread thread) {
        this.a.lazySet(sffVar, thread);
    }

    @Override // ihf
    public final boolean c(skf skfVar, ase aseVar, ase aseVar2) {
        return cjf.a(this.d, skfVar, aseVar, aseVar2);
    }

    @Override // ihf
    public final boolean d(skf skfVar, Object obj, Object obj2) {
        return cjf.a(this.e, skfVar, obj, obj2);
    }

    @Override // ihf
    public final boolean e(skf skfVar, sff sffVar, sff sffVar2) {
        return cjf.a(this.c, skfVar, sffVar, sffVar2);
    }
}
