// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ab8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sfb b;

    public /* synthetic */ ab8(sfb sfbVar, byte b) {
        this.a = b;
        this.b = sfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sfb sfbVar = this.b;
        switch (b) {
            case 0:
                sfbVar.dismiss();
                break;
            case 1:
                sfbVar.dismiss();
                break;
            default:
                sfbVar.onBackPressed();
                break;
        }
    }
}
