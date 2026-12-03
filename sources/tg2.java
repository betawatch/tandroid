// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh2 b;

    public /* synthetic */ tg2(sh2 sh2Var, byte b) {
        this.a = b;
        this.b = sh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sh2 sh2Var = this.b;
        switch (b) {
            case 0:
                sh2Var.u0();
                break;
            default:
                sh2Var.getMessagesController().e3(0, sh2Var.N, true);
                break;
        }
    }
}
