// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i42 b;

    public /* synthetic */ g42(i42 i42Var, byte b) {
        this.a = b;
        this.b = i42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i42 i42Var = this.b;
        switch (b) {
            case 0:
                if (i42Var.f != null) {
                    i42Var.w = wub.l(new StringBuilder("+"), i42Var.f.phone, nd8.g());
                    i42Var.s = i42Var.f;
                    pl.e3(new g42(i42Var, (byte) 1));
                    break;
                }
                break;
            default:
                i42Var.c.l(i42Var.w, false);
                break;
        }
    }
}
