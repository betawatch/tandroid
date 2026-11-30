// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ hm3(lm3 lm3Var, int i, byte b) {
        this.a = b;
        this.b = lm3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                lm3 lm3Var = this.b;
                lm3Var.postOnAnimation(new hm3(lm3Var, this.c, b));
                break;
            default:
                lm3 lm3Var2 = this.b;
                int i = this.c;
                if (lm3Var2.e && !lm3Var2.r && i == lm3Var2.F) {
                    lm3Var2.y = true;
                    lm3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
