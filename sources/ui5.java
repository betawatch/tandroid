// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ui5 extends xq {
    public final /* synthetic */ pl5 c;

    public ui5(pl5 pl5Var) {
        this.c = pl5Var;
    }

    @Override // xq
    public final int i(int i) {
        int size = this.c.f4.e.size();
        if (size <= 1 || size == 2) {
            return 6;
        }
        return (size != 3 || i == 0 || i == 1) ? 3 : 6;
    }
}
