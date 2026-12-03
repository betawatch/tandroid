// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class t44 implements bt5 {
    public final boolean a;

    public t44(boolean z) {
        this.a = z;
    }

    @Override // bt5
    public final lr7 b() {
        return null;
    }

    @Override // bt5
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
