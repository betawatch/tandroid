// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dj5 extends zq {
    public final /* synthetic */ yl5 c;

    public dj5(yl5 yl5Var) {
        this.c = yl5Var;
    }

    @Override // zq
    public final int i(int i) {
        int size = this.c.f4.e.size();
        if (size <= 1 || size == 2) {
            return 6;
        }
        return (size != 3 || i == 0 || i == 1) ? 3 : 6;
    }
}
