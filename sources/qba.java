// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qba extends k6a {
    public final /* synthetic */ AtomicReferenceArray g;

    public qba(long j, qba qbaVar, int i) {
        super(j, qbaVar, i);
        this.g = new AtomicReferenceArray(pba.f);
    }

    @Override // k6a
    public final int g() {
        return pba.f;
    }

    @Override // k6a
    public final void h(int i, oz2 oz2Var) {
        this.g.set(i, pba.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
