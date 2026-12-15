// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dd5 extends yp {
    public final /* synthetic */ xf5 c;

    public dd5(xf5 xf5Var) {
        this.c = xf5Var;
    }

    @Override // yp
    public final int i(int i) {
        int size = this.c.c4.e.size();
        if (size <= 1 || size == 2) {
            return 6;
        }
        return (size != 3 || i == 0 || i == 1) ? 3 : 6;
    }
}
