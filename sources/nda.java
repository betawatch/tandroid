// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nda extends i8a {
    public final /* synthetic */ AtomicReferenceArray g;

    public nda(long j, nda ndaVar, int i) {
        super(j, ndaVar, i);
        this.g = new AtomicReferenceArray(mda.f);
    }

    @Override // i8a
    public final int g() {
        return mda.f;
    }

    @Override // i8a
    public final void h(int i, d03 d03Var) {
        this.g.set(i, mda.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
