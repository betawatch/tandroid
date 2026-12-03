// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
