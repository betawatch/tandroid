// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class i9a extends c4a {
    public final /* synthetic */ AtomicReferenceArray g;

    public i9a(long j, i9a i9aVar, int i) {
        super(j, i9aVar, i);
        this.g = new AtomicReferenceArray(h9a.f);
    }

    @Override // c4a
    public final int g() {
        return h9a.f;
    }

    @Override // c4a
    public final void h(int i, qy2 qy2Var) {
        this.g.set(i, h9a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
