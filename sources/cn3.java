// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gn3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cn3(gn3 gn3Var, int i, byte b) {
        this.a = b;
        this.b = gn3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                gn3 gn3Var = this.b;
                gn3Var.postOnAnimation(new cn3(gn3Var, this.c, b));
                break;
            default:
                gn3 gn3Var2 = this.b;
                int i = this.c;
                if (gn3Var2.e && !gn3Var2.r && i == gn3Var2.F) {
                    gn3Var2.y = true;
                    gn3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
