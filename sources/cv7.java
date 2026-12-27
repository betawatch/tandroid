// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cv7 implements ws7 {
    public final int a;

    public cv7(int i) {
        v2h.e("Unsupported orientation", i == 0 || i == 90 || i == 180 || i == 270);
        this.a = i;
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cv7) && this.a == ((cv7) obj).a;
    }

    public final int hashCode() {
        return 527 + this.a;
    }

    public final String toString() {
        return "Orientation= " + this.a;
    }

    @Override // ws7
    public final void b(d67 d67Var) {
    }
}
