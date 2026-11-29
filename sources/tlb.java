// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tlb {
    public final int a;
    public final int b;

    public tlb(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tlb.class != obj.getClass()) {
            return false;
        }
        tlb tlbVar = (tlb) obj;
        return this.b == tlbVar.b && this.a == tlbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
