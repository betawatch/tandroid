// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
