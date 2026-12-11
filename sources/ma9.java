// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;
    public final /* synthetic */ ca9 c;

    public /* synthetic */ ma9(sp0 sp0Var, ca9 ca9Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = ca9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca9 ca9Var = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                am.f3(new ma9(sp0Var, ca9Var, (byte) 1));
                break;
            default:
                sp0Var.removeView(ca9Var);
                break;
        }
    }
}
