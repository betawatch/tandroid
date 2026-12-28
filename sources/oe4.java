// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class oe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ xe4 c;

    public /* synthetic */ oe4(String str, xe4 xe4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = xe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xe4 xe4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ue4.h(str).b(xe4Var);
                break;
            default:
                af4 h = ue4.h(str);
                h.c();
                h.l = xe4Var;
                h.d();
                break;
        }
    }
}
