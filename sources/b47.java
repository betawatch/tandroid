// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b47 extends yo {
    public final /* synthetic */ h47 c;

    public b47(h47 h47Var) {
        this.c = h47Var;
    }

    @Override // yo
    public final int i(int i) {
        h47 h47Var = this.c;
        x37 x37Var = h47Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = x37Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (x37Var.I() != null || x37Var.V != null) {
            i = i2;
        }
        a47 a47Var = h47Var.d;
        a47Var.z1();
        return a47Var.R.get(i);
    }
}
