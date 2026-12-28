// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i68 b;
    public final /* synthetic */ cz c;

    public /* synthetic */ g68(i68 i68Var, cz czVar, byte b) {
        this.a = b;
        this.b = i68Var;
        this.c = czVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cz czVar = this.c;
        i68 i68Var = this.b;
        switch (b) {
            case 0:
                i68Var.p(czVar, true);
                break;
            default:
                i68Var.f.f(new g68(i68Var, czVar, (byte) 0));
                break;
        }
    }
}
