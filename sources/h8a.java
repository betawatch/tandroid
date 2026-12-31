// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h8a extends j3a {
    public final /* synthetic */ AtomicReferenceArray g;

    public h8a(long j, h8a h8aVar, int i) {
        super(j, h8aVar, i);
        this.g = new AtomicReferenceArray(g8a.f);
    }

    @Override // j3a
    public final int g() {
        return g8a.f;
    }

    @Override // j3a
    public final void h(int i, ux2 ux2Var) {
        this.g.set(i, g8a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
