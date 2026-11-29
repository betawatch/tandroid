// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e7a extends a2a {
    public final /* synthetic */ AtomicReferenceArray g;

    public e7a(long j, e7a e7aVar, int i) {
        super(j, e7aVar, i);
        this.g = new AtomicReferenceArray(d7a.f);
    }

    @Override // a2a
    public final int g() {
        return d7a.f;
    }

    @Override // a2a
    public final void h(int i, sy2 sy2Var) {
        this.g.set(i, d7a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
