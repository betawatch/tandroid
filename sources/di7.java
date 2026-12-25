// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class di7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi7 b;

    public /* synthetic */ di7(mi7 mi7Var, byte b) {
        this.a = b;
        this.b = mi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mi7 mi7Var = this.b;
        switch (b) {
            case 0:
                boolean z = mi7Var.g0.d.r;
                ew ewVar = mi7Var.f;
                if (!z) {
                    ewVar.D0(ewVar.computeVerticalScrollRange() - (ewVar.computeVerticalScrollExtent() + ewVar.computeVerticalScrollOffset()), v28.Y3, ff2.V);
                    break;
                } else {
                    ewVar.D0(-ewVar.computeVerticalScrollOffset(), v28.Y3, ff2.V);
                    break;
                }
            default:
                mi7Var.g(true, false);
                break;
        }
    }
}
