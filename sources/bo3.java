// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bo3(fo3 fo3Var, int i, byte b) {
        this.a = b;
        this.b = fo3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                fo3 fo3Var = this.b;
                fo3Var.postOnAnimation(new bo3(fo3Var, this.c, b));
                break;
            default:
                fo3 fo3Var2 = this.b;
                int i = this.c;
                if (fo3Var2.e && !fo3Var2.r && i == fo3Var2.F) {
                    fo3Var2.y = true;
                    fo3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
