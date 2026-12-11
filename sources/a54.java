// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a54 implements tu5 {
    public final boolean a;

    public a54(boolean z) {
        this.a = z;
    }

    @Override // tu5
    public final yt7 b() {
        return null;
    }

    @Override // tu5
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
