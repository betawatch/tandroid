// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fo9(tm9 tm9Var, int i, byte b) {
        this.a = b;
        this.b = tm9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tm9 tm9Var = this.b;
        switch (b) {
            case 0:
                tm9Var.P();
                tm9Var.setSelection(Math.max(0, Math.min(i, tm9Var.length())));
                break;
            case 1:
                tm9Var.P();
                tm9Var.setSelection(Math.max(0, Math.min(i, tm9Var.length())));
                break;
            case 2:
                tm9Var.P();
                tm9Var.setSelection(Math.max(0, Math.min(i, tm9Var.length())));
                break;
            case 3:
                tm9Var.P();
                tm9Var.setSelection(Math.min(i, tm9Var.length()));
                break;
            default:
                tm9Var.P();
                tm9Var.setSelection(Math.max(0, Math.min(i, tm9Var.length())));
                break;
        }
    }
}
