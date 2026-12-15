// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class psb {
    public final int a;
    public final int b;

    public psb(int i, int i2) {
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
        if (obj == null || psb.class != obj.getClass()) {
            return false;
        }
        psb psbVar = (psb) obj;
        return this.b == psbVar.b && this.a == psbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
