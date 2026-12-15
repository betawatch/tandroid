// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k98 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o98 b;

    public /* synthetic */ k98(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                o98Var.c(true);
                o98Var.R.O1(null, 0, true);
                break;
            default:
                o98Var.c(true);
                o98Var.R.finishFragment();
                break;
        }
    }
}
