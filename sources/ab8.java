// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
