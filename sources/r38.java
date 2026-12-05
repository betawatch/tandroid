// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u38 b;
    public final /* synthetic */ ey c;

    public /* synthetic */ r38(u38 u38Var, ey eyVar, byte b) {
        this.a = b;
        this.b = u38Var;
        this.c = eyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ey eyVar = this.c;
        u38 u38Var = this.b;
        switch (b) {
            case 0:
                u38Var.p(eyVar, true);
                break;
            default:
                u38Var.f.f(new r38(u38Var, eyVar, (byte) 0));
                break;
        }
    }
}
