// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mof extends lhf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public mof(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // lhf
    public final lof a(rof rofVar) {
        return (lof) this.d.getAndSet(rofVar, lof.d);
    }

    @Override // lhf
    public final pof b(rof rofVar) {
        return (pof) this.c.getAndSet(rofVar, pof.c);
    }

    @Override // lhf
    public final void c(pof pofVar, pof pofVar2) {
        this.b.lazySet(pofVar, pofVar2);
    }

    @Override // lhf
    public final void d(pof pofVar, Thread thread) {
        this.a.lazySet(pofVar, thread);
    }

    @Override // lhf
    public final boolean e(rof rofVar, lof lofVar, lof lofVar2) {
        return ohf.a(this.d, rofVar, lofVar, lofVar2);
    }

    @Override // lhf
    public final boolean f(rof rofVar, Object obj, Object obj2) {
        return ohf.a(this.e, rofVar, obj, obj2);
    }

    @Override // lhf
    public final boolean g(rof rofVar, pof pofVar, pof pofVar2) {
        return ohf.a(this.c, rofVar, pofVar, pofVar2);
    }
}
