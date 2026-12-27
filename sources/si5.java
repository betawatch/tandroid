// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class si5 extends xq {
    public final /* synthetic */ nl5 c;

    public si5(nl5 nl5Var) {
        this.c = nl5Var;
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
