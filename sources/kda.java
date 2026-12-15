// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kda extends f8a {
    public final /* synthetic */ AtomicReferenceArray g;

    public kda(long j, kda kdaVar, int i) {
        super(j, kdaVar, i);
        this.g = new AtomicReferenceArray(jda.f);
    }

    @Override // f8a
    public final int g() {
        return jda.f;
    }

    @Override // f8a
    public final void h(int i, d03 d03Var) {
        this.g.set(i, jda.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
