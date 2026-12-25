// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class oj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ oj4(wj4 wj4Var, int i, byte b) {
        this.a = b;
        this.b = wj4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wj4 wj4Var = this.b;
        switch (b) {
            case 0:
                kk4 kk4Var = wj4Var.h0;
                if (kk4Var != null) {
                    kk4Var.b(wj4Var, i);
                }
                wj4Var.g();
                break;
            case 1:
                wj4Var.G0.add(Integer.valueOf(i));
                break;
            case 2:
                wj4Var.G0.remove(Integer.valueOf(i));
                break;
            default:
                wj4Var.G0.remove(Integer.valueOf(i));
                break;
        }
    }
}
