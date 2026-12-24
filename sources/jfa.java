// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jfa extends daa {
    public final /* synthetic */ AtomicReferenceArray g;

    public jfa(long j, jfa jfaVar, int i) {
        super(j, jfaVar, i);
        this.g = new AtomicReferenceArray(ifa.f);
    }

    @Override // daa
    public final int g() {
        return ifa.f;
    }

    @Override // daa
    public final void h(int i, a03 a03Var) {
        this.g.set(i, ifa.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
