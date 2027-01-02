// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class kr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ kr6(ut6 ut6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = ut6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.u0[z ? 1 : 0] = i;
                break;
            default:
                ut6Var.A0[z ? 1 : 0] = false;
                ut6Var.B0[z ? 1 : 0] = true;
                ut6Var.u0[z ? 1 : 0] = i;
                break;
        }
    }
}
