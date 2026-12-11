// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class drb {
    public final int a;
    public final int b;

    public drb(int i, int i2) {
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
        if (obj == null || drb.class != obj.getClass()) {
            return false;
        }
        drb drbVar = (drb) obj;
        return this.b == drbVar.b && this.a == drbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
