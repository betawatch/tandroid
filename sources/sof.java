// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sof extends rhf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public sof(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // rhf
    public final rof a(xof xofVar) {
        return (rof) this.d.getAndSet(xofVar, rof.d);
    }

    @Override // rhf
    public final vof b(xof xofVar) {
        return (vof) this.c.getAndSet(xofVar, vof.c);
    }

    @Override // rhf
    public final void c(vof vofVar, vof vofVar2) {
        this.b.lazySet(vofVar, vofVar2);
    }

    @Override // rhf
    public final void d(vof vofVar, Thread thread) {
        this.a.lazySet(vofVar, thread);
    }

    @Override // rhf
    public final boolean e(xof xofVar, rof rofVar, rof rofVar2) {
        return uhf.a(this.d, xofVar, rofVar, rofVar2);
    }

    @Override // rhf
    public final boolean f(xof xofVar, Object obj, Object obj2) {
        return uhf.a(this.e, xofVar, obj, obj2);
    }

    @Override // rhf
    public final boolean g(xof xofVar, vof vofVar, vof vofVar2) {
        return uhf.a(this.c, xofVar, vofVar, vofVar2);
    }
}
