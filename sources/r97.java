// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aa7 b;

    public /* synthetic */ r97(aa7 aa7Var, byte b) {
        this.a = b;
        this.b = aa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aa7 aa7Var = this.b;
        switch (b) {
            case 0:
                boolean z = aa7Var.d0.d.r;
                su suVar = aa7Var.f;
                if (!z) {
                    suVar.B0(suVar.computeVerticalScrollRange() - (suVar.computeVerticalScrollExtent() + suVar.computeVerticalScrollOffset()), rt7.Y3, pc2.V);
                    break;
                } else {
                    suVar.B0(-suVar.computeVerticalScrollOffset(), rt7.Y3, pc2.V);
                    break;
                }
            default:
                aa7Var.g(true, false);
                break;
        }
    }
}
