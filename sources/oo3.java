// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ oo3(so3 so3Var, int i, byte b) {
        this.a = b;
        this.b = so3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                so3 so3Var = this.b;
                so3Var.postOnAnimation(new oo3(so3Var, this.c, b));
                break;
            default:
                so3 so3Var2 = this.b;
                int i = this.c;
                if (so3Var2.e && !so3Var2.r && i == so3Var2.F) {
                    so3Var2.y = true;
                    so3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
