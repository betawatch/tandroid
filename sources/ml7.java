// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ml7 implements gj7 {
    public final int a;

    public ml7(int i) {
        a7i.e("Unsupported orientation", i == 0 || i == 90 || i == 180 || i == 270);
        this.a = i;
    }

    @Override // gj7
    public final qq4 a() {
        return null;
    }

    @Override // gj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ml7) && this.a == ((ml7) obj).a;
    }

    public final int hashCode() {
        return 527 + this.a;
    }

    public final String toString() {
        return "Orientation= " + this.a;
    }

    @Override // gj7
    public final void b(cx6 cx6Var) {
    }
}
