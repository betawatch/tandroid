// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tzh extends eki {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public tzh(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // eki
    public final void a(adi adiVar, adi adiVar2) {
        this.b.lazySet(adiVar, adiVar2);
    }

    @Override // eki
    public final void b(adi adiVar, Thread thread) {
        this.a.lazySet(adiVar, thread);
    }

    @Override // eki
    public final boolean c(aii aiiVar, iph iphVar, iph iphVar2) {
        return rmi.a(this.d, aiiVar, iphVar, iphVar2);
    }

    @Override // eki
    public final boolean d(aii aiiVar, Object obj, Object obj2) {
        return rmi.a(this.e, aiiVar, obj, obj2);
    }

    @Override // eki
    public final boolean e(aii aiiVar, adi adiVar, adi adiVar2) {
        return rmi.a(this.c, aiiVar, adiVar, adiVar2);
    }
}
