// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ap3(ep3 ep3Var, int i, byte b) {
        this.a = b;
        this.b = ep3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ep3 ep3Var = this.b;
                ep3Var.postOnAnimation(new ap3(ep3Var, this.c, b));
                break;
            default:
                ep3 ep3Var2 = this.b;
                int i = this.c;
                if (ep3Var2.e && !ep3Var2.r && i == ep3Var2.I) {
                    ep3Var2.y = true;
                    ep3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
