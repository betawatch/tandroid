// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qmb {
    public final int a;
    public final int b;

    public qmb(int i, int i2) {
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
        if (obj == null || qmb.class != obj.getClass()) {
            return false;
        }
        qmb qmbVar = (qmb) obj;
        return this.b == qmbVar.b && this.a == qmbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
