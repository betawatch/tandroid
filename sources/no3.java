// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ no3(ro3 ro3Var, int i, byte b) {
        this.a = b;
        this.b = ro3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ro3 ro3Var = this.b;
                ro3Var.postOnAnimation(new no3(ro3Var, this.c, b));
                break;
            default:
                ro3 ro3Var2 = this.b;
                int i = this.c;
                if (ro3Var2.e && !ro3Var2.r && i == ro3Var2.F) {
                    ro3Var2.y = true;
                    ro3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
