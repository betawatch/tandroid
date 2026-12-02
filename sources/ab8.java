// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
