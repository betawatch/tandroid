// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh2 b;

    public /* synthetic */ ah2(zh2 zh2Var, byte b) {
        this.a = b;
        this.b = zh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zh2 zh2Var = this.b;
        switch (b) {
            case 0:
                zh2Var.v0();
                break;
            default:
                zh2Var.getMessagesController().e3(0, zh2Var.N, true);
                break;
        }
    }
}
