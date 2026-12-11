// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ao3(eo3 eo3Var, int i, byte b) {
        this.a = b;
        this.b = eo3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                eo3 eo3Var = this.b;
                eo3Var.postOnAnimation(new ao3(eo3Var, this.c, b));
                break;
            default:
                eo3 eo3Var2 = this.b;
                int i = this.c;
                if (eo3Var2.e && !eo3Var2.r && i == eo3Var2.F) {
                    eo3Var2.y = true;
                    eo3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
