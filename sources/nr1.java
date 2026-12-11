// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nr1 extends u11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ td2 f;
    public final /* synthetic */ hw1 g;

    public /* synthetic */ nr1(hw1 hw1Var, int i, td2 td2Var, byte b) {
        this.d = b;
        this.g = hw1Var;
        this.e = i;
        this.f = td2Var;
    }

    @Override // u11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    am.g3(new ae((Object) this, this.e, (byte) 17), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    am.g3(new ae((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    am.g3(new ae((Object) this, this.e, (byte) 20), 240L);
                    break;
                }
                break;
        }
    }

    @Override // u11
    public final void d() {
        byte b = this.d;
        td2 td2Var = this.f;
        int i = this.e;
        hw1 hw1Var = this.g;
        switch (b) {
            case 0:
                hw1Var.yc = i;
                hw1Var.zc = 6;
                td2Var.invalidate();
                break;
            case 1:
                hw1Var.yc = i;
                hw1Var.zc = 5;
                hw1Var.Bc = null;
                td2Var.invalidate();
                break;
            default:
                hw1Var.yc = i;
                hw1Var.zc = 7;
                td2Var.invalidate();
                break;
        }
    }
}
