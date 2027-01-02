// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v3a extends zy9 {
    public final /* synthetic */ AtomicReferenceArray g;

    public v3a(long j, v3a v3aVar, int i) {
        super(j, v3aVar, i);
        this.g = new AtomicReferenceArray(u3a.f);
    }

    @Override // zy9
    public final int g() {
        return u3a.f;
    }

    @Override // zy9
    public final void h(int i, uw2 uw2Var) {
        this.g.set(i, u3a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
