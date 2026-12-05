// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fba extends a6a {
    public final /* synthetic */ AtomicReferenceArray g;

    public fba(long j, fba fbaVar, int i) {
        super(j, fbaVar, i);
        this.g = new AtomicReferenceArray(eba.f);
    }

    @Override // a6a
    public final int g() {
        return eba.f;
    }

    @Override // a6a
    public final void h(int i, jz2 jz2Var) {
        this.g.set(i, eba.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
