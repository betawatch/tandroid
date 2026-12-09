// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hrb {
    public final int a;
    public final int b;

    public hrb(int i, int i2) {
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
        if (obj == null || hrb.class != obj.getClass()) {
            return false;
        }
        hrb hrbVar = (hrb) obj;
        return this.b == hrbVar.b && this.a == hrbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
