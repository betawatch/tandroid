// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
