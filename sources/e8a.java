// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e8a extends z2a {
    public final /* synthetic */ AtomicReferenceArray g;

    public e8a(long j, e8a e8aVar, int i) {
        super(j, e8aVar, i);
        this.g = new AtomicReferenceArray(d8a.f);
    }

    @Override // z2a
    public final int g() {
        return d8a.f;
    }

    @Override // z2a
    public final void h(int i, xx2 xx2Var) {
        this.g.set(i, d8a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
