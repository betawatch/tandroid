// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dr1 extends l11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ bd2 f;
    public final /* synthetic */ zv1 g;

    public /* synthetic */ dr1(zv1 zv1Var, int i, bd2 bd2Var, byte b) {
        this.d = b;
        this.g = zv1Var;
        this.e = i;
        this.f = bd2Var;
    }

    @Override // l11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    hm.d3(new ze((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    hm.d3(new ze((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    hm.d3(new ze((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
        }
    }

    @Override // l11
    public final void d() {
        byte b = this.d;
        bd2 bd2Var = this.f;
        int i = this.e;
        zv1 zv1Var = this.g;
        switch (b) {
            case 0:
                zv1Var.oc = i;
                zv1Var.pc = 6;
                bd2Var.invalidate();
                break;
            case 1:
                zv1Var.oc = i;
                zv1Var.pc = 5;
                zv1Var.rc = null;
                bd2Var.invalidate();
                break;
            default:
                zv1Var.oc = i;
                zv1Var.pc = 7;
                bd2Var.invalidate();
                break;
        }
    }
}
