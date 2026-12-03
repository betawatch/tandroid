// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tn3(xn3 xn3Var, int i, byte b) {
        this.a = b;
        this.b = xn3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                xn3 xn3Var = this.b;
                xn3Var.postOnAnimation(new tn3(xn3Var, this.c, b));
                break;
            default:
                xn3 xn3Var2 = this.b;
                int i = this.c;
                if (xn3Var2.e && !xn3Var2.r && i == xn3Var2.F) {
                    xn3Var2.y = true;
                    xn3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
