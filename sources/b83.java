// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b83 {
    public final r89 a;
    public final boolean b;

    public b83(r89 r89Var, boolean z) {
        this.a = r89Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b83) {
            b83 b83Var = (b83) obj;
            if (b83Var.a.equals(this.a) && b83Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
