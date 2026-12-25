// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class es3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ es3(is3 is3Var, int i, byte b) {
        this.a = b;
        this.b = is3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                is3 is3Var = this.b;
                is3Var.postOnAnimation(new es3(is3Var, this.c, b));
                break;
            default:
                is3 is3Var2 = this.b;
                int i = this.c;
                if (is3Var2.e && !is3Var2.r && i == is3Var2.I) {
                    is3Var2.y = true;
                    is3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
