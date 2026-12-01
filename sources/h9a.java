// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class h9a extends b4a {
    public final /* synthetic */ AtomicReferenceArray g;

    public h9a(long j, h9a h9aVar, int i) {
        super(j, h9aVar, i);
        this.g = new AtomicReferenceArray(g9a.f);
    }

    @Override // b4a
    public final int g() {
        return g9a.f;
    }

    @Override // b4a
    public final void h(int i, qy2 qy2Var) {
        this.g.set(i, g9a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
