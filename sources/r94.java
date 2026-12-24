// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r94 implements v16 {
    public final boolean a;

    public r94(boolean z) {
        this.a = z;
    }

    @Override // v16
    public final o28 b() {
        return null;
    }

    @Override // v16
    public final boolean isActive() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.a ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
