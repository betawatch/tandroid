// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ilb {
    public final int a;
    public final int b;

    public ilb(int i, int i2) {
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
        if (obj == null || ilb.class != obj.getClass()) {
            return false;
        }
        ilb ilbVar = (ilb) obj;
        return this.b == ilbVar.b && this.a == ilbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
