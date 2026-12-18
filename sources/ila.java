// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ila extends bga {
    public final /* synthetic */ AtomicReferenceArray g;

    public ila(long j, ila ilaVar, int i) {
        super(j, ilaVar, i);
        this.g = new AtomicReferenceArray(hla.f);
    }

    @Override // bga
    public final int g() {
        return hla.f;
    }

    @Override // bga
    public final void h(int i, i13 i13Var) {
        this.g.set(i, hla.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
