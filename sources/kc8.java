// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fhb b;

    public /* synthetic */ kc8(fhb fhbVar, byte b) {
        this.a = b;
        this.b = fhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fhb fhbVar = this.b;
        switch (b) {
            case 0:
                fhbVar.dismiss();
                break;
            case 1:
                fhbVar.dismiss();
                break;
            default:
                fhbVar.onBackPressed();
                break;
        }
    }
}
