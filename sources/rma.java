// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rma extends jha {
    public final /* synthetic */ AtomicReferenceArray g;

    public rma(long j, rma rmaVar, int i) {
        super(j, rmaVar, i);
        this.g = new AtomicReferenceArray(qma.f);
    }

    @Override // jha
    public final int g() {
        return qma.f;
    }

    @Override // jha
    public final void h(int i, c23 c23Var) {
        this.g.set(i, qma.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
