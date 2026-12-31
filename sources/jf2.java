// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig2 b;

    public /* synthetic */ jf2(ig2 ig2Var, byte b) {
        this.a = b;
        this.b = ig2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ig2 ig2Var = this.b;
        switch (b) {
            case 0:
                ig2Var.B0();
                break;
            default:
                ig2Var.getMessagesController().h3(0, ig2Var.Q, true);
                break;
        }
    }
}
