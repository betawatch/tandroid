// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jea extends k9a {
    public final /* synthetic */ AtomicReferenceArray g;

    public jea(long j, jea jeaVar, int i) {
        super(j, jeaVar, i);
        this.g = new AtomicReferenceArray(iea.f);
    }

    @Override // k9a
    public final int g() {
        return iea.f;
    }

    @Override // k9a
    public final void h(int i, jz2 jz2Var) {
        this.g.set(i, iea.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
