// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh8 implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh8 b;

    public /* synthetic */ oh8(sh8 sh8Var, byte b) {
        this.a = b;
        this.b = sh8Var;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        sh8 sh8Var = this.b;
        switch (b) {
            case 0:
                sh8Var.c(true);
                sh8Var.U.V1(null, 0, true);
                break;
            default:
                sh8Var.c(true);
                sh8Var.U.finishFragment();
                break;
        }
    }
}
