// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ nc1(oc1 oc1Var, boolean z, byte b) {
        this.a = b;
        this.b = oc1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        oc1 oc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    oc1Var.Y0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    oc1Var.c1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
