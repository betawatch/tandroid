// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kca extends e7a {
    public final /* synthetic */ AtomicReferenceArray g;

    public kca(long j, kca kcaVar, int i) {
        super(j, kcaVar, i);
        this.g = new AtomicReferenceArray(jca.f);
    }

    @Override // e7a
    public final int g() {
        return jca.f;
    }

    @Override // e7a
    public final void h(int i, tz2 tz2Var) {
        this.g.set(i, jca.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
