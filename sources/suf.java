// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class suf extends rnf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public suf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // rnf
    public final ruf a(xuf xufVar) {
        return (ruf) this.d.getAndSet(xufVar, ruf.d);
    }

    @Override // rnf
    public final vuf b(xuf xufVar) {
        return (vuf) this.c.getAndSet(xufVar, vuf.c);
    }

    @Override // rnf
    public final void c(vuf vufVar, vuf vufVar2) {
        this.b.lazySet(vufVar, vufVar2);
    }

    @Override // rnf
    public final void d(vuf vufVar, Thread thread) {
        this.a.lazySet(vufVar, thread);
    }

    @Override // rnf
    public final boolean e(xuf xufVar, ruf rufVar, ruf rufVar2) {
        return unf.a(this.d, xufVar, rufVar, rufVar2);
    }

    @Override // rnf
    public final boolean f(xuf xufVar, Object obj, Object obj2) {
        return unf.a(this.e, xufVar, obj, obj2);
    }

    @Override // rnf
    public final boolean g(xuf xufVar, vuf vufVar, vuf vufVar2) {
        return unf.a(this.c, xufVar, vufVar, vufVar2);
    }
}
