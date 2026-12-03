// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ sn3(wn3 wn3Var, int i, byte b) {
        this.a = b;
        this.b = wn3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                wn3 wn3Var = this.b;
                wn3Var.postOnAnimation(new sn3(wn3Var, this.c, b));
                break;
            default:
                wn3 wn3Var2 = this.b;
                int i = this.c;
                if (wn3Var2.e && !wn3Var2.r && i == wn3Var2.F) {
                    wn3Var2.y = true;
                    wn3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
