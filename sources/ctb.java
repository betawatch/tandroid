// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ctb {
    public final int a;
    public final int b;

    public ctb(int i, int i2) {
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
        if (obj == null || ctb.class != obj.getClass()) {
            return false;
        }
        ctb ctbVar = (ctb) obj;
        return this.b == ctbVar.b && this.a == ctbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
