// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cm3(gm3 gm3Var, int i, byte b) {
        this.a = b;
        this.b = gm3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                gm3 gm3Var = this.b;
                gm3Var.postOnAnimation(new cm3(gm3Var, this.c, b));
                break;
            default:
                gm3 gm3Var2 = this.b;
                int i = this.c;
                if (gm3Var2.e && !gm3Var2.r && i == gm3Var2.I) {
                    gm3Var2.y = true;
                    gm3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
