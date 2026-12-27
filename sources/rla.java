// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rla extends kga {
    public final /* synthetic */ AtomicReferenceArray g;

    public rla(long j, rla rlaVar, int i) {
        super(j, rlaVar, i);
        this.g = new AtomicReferenceArray(qla.f);
    }

    @Override // kga
    public final int g() {
        return qla.f;
    }

    @Override // kga
    public final void h(int i, b23 b23Var) {
        this.g.set(i, qla.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
