// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e3c {
    public final int a;
    public final int b;

    public e3c(int i, int i2) {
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
        if (obj == null || e3c.class != obj.getClass()) {
            return false;
        }
        e3c e3cVar = (e3c) obj;
        return this.b == e3cVar.b && this.a == e3cVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
