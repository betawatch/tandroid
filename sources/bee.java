// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bee {
    public final int a;
    public final int b;

    public bee(int i, int i2) {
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
        if (obj == null || bee.class != obj.getClass()) {
            return false;
        }
        bee beeVar = (bee) obj;
        return this.b == beeVar.b && this.a == beeVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
