// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ an3(en3 en3Var, int i, byte b) {
        this.a = b;
        this.b = en3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                en3 en3Var = this.b;
                en3Var.postOnAnimation(new an3(en3Var, this.c, b));
                break;
            default:
                en3 en3Var2 = this.b;
                int i = this.c;
                if (en3Var2.e && !en3Var2.r && i == en3Var2.F) {
                    en3Var2.y = true;
                    en3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
