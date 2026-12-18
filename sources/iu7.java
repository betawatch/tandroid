// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iu7 implements cs7 {
    public final int a;

    public iu7(int i) {
        nif.e("Unsupported orientation", i == 0 || i == 90 || i == 180 || i == 270);
        this.a = i;
    }

    @Override // cs7
    public final ew4 a() {
        return null;
    }

    @Override // cs7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iu7) && this.a == ((iu7) obj).a;
    }

    public final int hashCode() {
        return 527 + this.a;
    }

    public final String toString() {
        return "Orientation= " + this.a;
    }

    @Override // cs7
    public final void b(m57 m57Var) {
    }
}
