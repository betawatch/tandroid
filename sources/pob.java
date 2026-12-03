// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pob {
    public final int a;
    public final int b;

    public pob(int i, int i2) {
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
        if (obj == null || pob.class != obj.getClass()) {
            return false;
        }
        pob pobVar = (pob) obj;
        return this.b == pobVar.b && this.a == pobVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
