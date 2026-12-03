// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q97 b;

    public /* synthetic */ h97(q97 q97Var, byte b) {
        this.a = b;
        this.b = q97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q97 q97Var = this.b;
        switch (b) {
            case 0:
                boolean z = q97Var.d0.d.r;
                su suVar = q97Var.f;
                if (!z) {
                    suVar.B0(suVar.computeVerticalScrollRange() - (suVar.computeVerticalScrollExtent() + suVar.computeVerticalScrollOffset()), es7.Y3, qc2.V);
                    break;
                } else {
                    suVar.B0(-suVar.computeVerticalScrollOffset(), es7.Y3, qc2.V);
                    break;
                }
            default:
                q97Var.g(true, false);
                break;
        }
    }
}
