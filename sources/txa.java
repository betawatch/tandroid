// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
