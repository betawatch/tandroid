// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a0i extends cji {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public a0i(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // cji
    public final void a(gdi gdiVar, gdi gdiVar2) {
        this.b.lazySet(gdiVar, gdiVar2);
    }

    @Override // cji
    public final void b(gdi gdiVar, Thread thread) {
        this.a.lazySet(gdiVar, thread);
    }

    @Override // cji
    public final boolean c(gii giiVar, pph pphVar, pph pphVar2) {
        return jli.a(this.d, giiVar, pphVar, pphVar2);
    }

    @Override // cji
    public final boolean d(gii giiVar, Object obj, Object obj2) {
        return jli.a(this.e, giiVar, obj, obj2);
    }

    @Override // cji
    public final boolean e(gii giiVar, gdi gdiVar, gdi gdiVar2) {
        return jli.a(this.c, giiVar, gdiVar, gdiVar2);
    }
}
