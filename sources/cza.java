// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;
    public final /* synthetic */ zz4 c;

    public /* synthetic */ cza(d2b d2bVar, zz4 zz4Var, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = zz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zz4 zz4Var = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                if (zz4Var != null) {
                    zz4Var.dismiss();
                    d2bVar.M0 = true;
                }
                d2bVar.dismiss();
                break;
            default:
                if (zz4Var != null) {
                    zz4Var.dismiss();
                    d2bVar.M0 = true;
                }
                d2bVar.dismiss();
                break;
        }
    }
}
