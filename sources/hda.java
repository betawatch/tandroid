// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hda extends c8a {
    public final /* synthetic */ AtomicReferenceArray g;

    public hda(long j, hda hdaVar, int i) {
        super(j, hdaVar, i);
        this.g = new AtomicReferenceArray(gda.f);
    }

    @Override // c8a
    public final int g() {
        return gda.f;
    }

    @Override // c8a
    public final void h(int i, d03 d03Var) {
        this.g.set(i, gda.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
