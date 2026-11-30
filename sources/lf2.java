// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg2 b;

    public /* synthetic */ lf2(kg2 kg2Var, byte b) {
        this.a = b;
        this.b = kg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kg2 kg2Var = this.b;
        switch (b) {
            case 0:
                kg2Var.s0();
                break;
            default:
                kg2Var.getMessagesController().e3(0, kg2Var.N, true);
                break;
        }
    }
}
