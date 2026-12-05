// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ofb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ufb b;

    public /* synthetic */ ofb(ufb ufbVar, byte b) {
        this.a = b;
        this.b = ufbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                ufbVar.b();
                break;
            case 1:
                pl.e3(new ofb(ufbVar, (byte) 0));
                break;
            case 2:
                ufbVar.dismiss();
                break;
            default:
                pw9 pw9Var = ufbVar.I;
                if (pw9Var != null) {
                    pw9Var.a(null);
                    ufbVar.I = null;
                }
                ufbVar.dismiss();
                break;
        }
    }
}
