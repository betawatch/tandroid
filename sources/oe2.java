// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nf2 b;

    public /* synthetic */ oe2(nf2 nf2Var, byte b) {
        this.a = b;
        this.b = nf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nf2 nf2Var = this.b;
        switch (b) {
            case 0:
                nf2Var.C0();
                break;
            default:
                nf2Var.getMessagesController().h3(0, nf2Var.Q, true);
                break;
        }
    }
}
