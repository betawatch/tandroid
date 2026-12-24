// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uv7 implements ot7 {
    public final int a;

    public uv7(int i) {
        alf.e("Unsupported orientation", i == 0 || i == 90 || i == 180 || i == 270);
        this.a = i;
    }

    @Override // ot7
    public final ix4 a() {
        return null;
    }

    @Override // ot7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uv7) && this.a == ((uv7) obj).a;
    }

    public final int hashCode() {
        return 527 + this.a;
    }

    public final String toString() {
        return "Orientation= " + this.a;
    }

    @Override // ot7
    public final void b(y67 y67Var) {
    }
}
