// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class u44 implements ct5 {
    public final boolean a;

    public u44(boolean z) {
        this.a = z;
    }

    @Override // ct5
    public final lr7 b() {
        return null;
    }

    @Override // ct5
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
