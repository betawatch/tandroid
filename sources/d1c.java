// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d1c {
    public final int a;
    public final int b;

    public d1c(int i, int i2) {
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
        if (obj == null || d1c.class != obj.getClass()) {
            return false;
        }
        d1c d1cVar = (d1c) obj;
        return this.b == d1cVar.b && this.a == d1cVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
