// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dca extends y6a {
    public final /* synthetic */ AtomicReferenceArray g;

    public dca(long j, dca dcaVar, int i) {
        super(j, dcaVar, i);
        this.g = new AtomicReferenceArray(cca.f);
    }

    @Override // y6a
    public final int g() {
        return cca.f;
    }

    @Override // y6a
    public final void h(int i, qz2 qz2Var) {
        this.g.set(i, cca.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
