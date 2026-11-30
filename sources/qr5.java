// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qr5 extends sq5 {
    public final /* synthetic */ br5 c;

    public qr5(br5 br5Var) {
        this.c = br5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        br5 br5Var = this.c;
        switch (br5Var.d) {
            case 0:
                zt7 zt7Var = ((ed9) br5Var.e).e;
                u0f.j(i, zt7Var.c);
                return new yt7(zt7Var, i);
            default:
                zt7 zt7Var2 = ((ed9) br5Var.e).e;
                u0f.j(i, zt7Var2.c);
                return zt7Var2.a[i];
        }
    }

    @Override // mq5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
