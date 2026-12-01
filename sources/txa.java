// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class txa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;

    public /* synthetic */ txa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.V1();
                break;
            case 1:
                xzaVar.onBackPressed();
                break;
            default:
                new wg5(xzaVar.getContext()).show();
                break;
        }
    }
}
