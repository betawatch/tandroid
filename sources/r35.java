// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class r35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s04 b;
    public final /* synthetic */ int c;

    public /* synthetic */ r35(s04 s04Var, int i, byte b) {
        this.a = b;
        this.b = s04Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        s04 s04Var = this.b;
        switch (b) {
            case 0:
                r07 r07Var = ((t35) ((oo3) s04Var.f).d).d;
                if (r07Var != null) {
                    r07Var.j(i);
                    break;
                }
                break;
            default:
                r07 r07Var2 = ((t35) ((oo3) s04Var.f).d).d;
                if (r07Var2 != null) {
                    r07Var2.k(i);
                    break;
                }
                break;
        }
    }
}
