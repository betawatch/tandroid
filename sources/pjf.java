// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pjf extends gcf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public pjf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // gcf
    public final ojf a(ujf ujfVar) {
        return (ojf) this.d.getAndSet(ujfVar, ojf.d);
    }

    @Override // gcf
    public final sjf b(ujf ujfVar) {
        return (sjf) this.c.getAndSet(ujfVar, sjf.c);
    }

    @Override // gcf
    public final void c(sjf sjfVar, sjf sjfVar2) {
        this.b.lazySet(sjfVar, sjfVar2);
    }

    @Override // gcf
    public final void d(sjf sjfVar, Thread thread) {
        this.a.lazySet(sjfVar, thread);
    }

    @Override // gcf
    public final boolean e(ujf ujfVar, ojf ojfVar, ojf ojfVar2) {
        return icf.a(this.d, ujfVar, ojfVar, ojfVar2);
    }

    @Override // gcf
    public final boolean f(ujf ujfVar, Object obj, Object obj2) {
        return icf.a(this.e, ujfVar, obj, obj2);
    }

    @Override // gcf
    public final boolean g(ujf ujfVar, sjf sjfVar, sjf sjfVar2) {
        return icf.a(this.c, ujfVar, sjfVar, sjfVar2);
    }
}
