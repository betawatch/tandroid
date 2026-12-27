// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ald {
    public final int a;
    public final int b;

    public ald(int i, int i2) {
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
        if (obj == null || ald.class != obj.getClass()) {
            return false;
        }
        ald aldVar = (ald) obj;
        return this.b == aldVar.b && this.a == aldVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
