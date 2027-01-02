// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f12 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ sz1(f12 f12Var, boolean z, byte b) {
        this.a = b;
        this.b = f12Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        f12 f12Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    f12Var.F0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    f12Var.H0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    f12Var.getClass();
                    break;
                } else {
                    f12Var.E2.setVisibility(4);
                    break;
                }
        }
    }
}
