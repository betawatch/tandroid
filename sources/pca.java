// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pca extends p7a {
    public final /* synthetic */ AtomicReferenceArray g;

    public pca(long j, pca pcaVar, int i) {
        super(j, pcaVar, i);
        this.g = new AtomicReferenceArray(oca.f);
    }

    @Override // p7a
    public final int g() {
        return oca.f;
    }

    @Override // p7a
    public final void h(int i, hz2 hz2Var) {
        this.g.set(i, oca.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
