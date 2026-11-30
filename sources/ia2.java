// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ va2 b;

    public /* synthetic */ ia2(va2 va2Var, byte b) {
        this.a = b;
        this.b = va2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                id idVar = va2Var.r;
                if (idVar != null) {
                    idVar.setOnCancelListener(new cs0(va2Var, (byte) 6));
                    va2Var.showDialog(va2Var.r);
                    break;
                }
                break;
            case 1:
                va2Var.getMessagesController().e3(0, va2Var.F, true);
                break;
            default:
                va2Var.getMessagesController().e3(0, va2Var.F, true);
                break;
        }
    }
}
