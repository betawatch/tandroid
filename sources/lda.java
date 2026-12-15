// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lda extends g8a {
    public final /* synthetic */ AtomicReferenceArray g;

    public lda(long j, lda ldaVar, int i) {
        super(j, ldaVar, i);
        this.g = new AtomicReferenceArray(kda.f);
    }

    @Override // g8a
    public final int g() {
        return kda.f;
    }

    @Override // g8a
    public final void h(int i, d03 d03Var) {
        this.g.set(i, kda.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
