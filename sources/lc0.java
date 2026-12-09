// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lc0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc0 b;

    public /* synthetic */ lc0(wc0 wc0Var, byte b) {
        this.a = b;
        this.b = wc0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        wc0 wc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    wc0Var.i0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    wc0Var.i0();
                }
                if (i == 1) {
                    wc0Var.k0();
                    break;
                }
                break;
        }
    }
}
