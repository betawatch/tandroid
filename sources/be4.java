// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class be4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ be4(je4 je4Var, int i, byte b) {
        this.a = b;
        this.b = je4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                xe4 xe4Var = je4Var.g0;
                if (xe4Var != null) {
                    xe4Var.b(je4Var, i);
                }
                je4Var.g();
                break;
            case 1:
                je4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                je4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                je4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
