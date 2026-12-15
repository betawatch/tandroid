// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class o54 implements ov5 {
    public final boolean a;

    public o54(boolean z) {
        this.a = z;
    }

    @Override // ov5
    public final uu7 b() {
        return null;
    }

    @Override // ov5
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
