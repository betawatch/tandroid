// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class p54 implements dw5 {
    public final boolean a;

    public p54(boolean z) {
        this.a = z;
    }

    @Override // dw5
    public final dw7 b() {
        return null;
    }

    @Override // dw5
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
