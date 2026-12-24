// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ivb {
    public final int a;
    public final int b;

    public ivb(int i, int i2) {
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
        if (obj == null || ivb.class != obj.getClass()) {
            return false;
        }
        ivb ivbVar = (ivb) obj;
        return this.b == ivbVar.b && this.a == ivbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
