// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ooi extends jni {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public ooi(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // jni
    public final noi a(toi toiVar) {
        return (noi) this.d.getAndSet(toiVar, noi.d);
    }

    @Override // jni
    public final roi b(toi toiVar) {
        return (roi) this.c.getAndSet(toiVar, roi.c);
    }

    @Override // jni
    public final void c(roi roiVar, roi roiVar2) {
        this.b.lazySet(roiVar, roiVar2);
    }

    @Override // jni
    public final void d(roi roiVar, Thread thread) {
        this.a.lazySet(roiVar, thread);
    }

    @Override // jni
    public final boolean e(toi toiVar, noi noiVar, noi noiVar2) {
        return lni.a(this.d, toiVar, noiVar, noiVar2);
    }

    @Override // jni
    public final boolean f(toi toiVar, Object obj, Object obj2) {
        return lni.a(this.e, toiVar, obj, obj2);
    }

    @Override // jni
    public final boolean g(toi toiVar, roi roiVar, roi roiVar2) {
        return lni.a(this.c, toiVar, roiVar, roiVar2);
    }
}
