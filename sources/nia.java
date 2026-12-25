// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oia b;

    public /* synthetic */ nia(oia oiaVar, byte b) {
        this.a = b;
        this.b = oiaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oia oiaVar = this.b;
        switch (b) {
            case 0:
                oiaVar.dismiss();
                break;
            default:
                oiaVar.b();
                break;
        }
    }
}
