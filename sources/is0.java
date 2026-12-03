// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os0 b;

    public /* synthetic */ is0(os0 os0Var, byte b) {
        this.a = b;
        this.b = os0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        os0 os0Var = this.b;
        switch (b) {
            case 0:
                os0Var.l0();
                break;
            default:
                os0Var.getSendMessagesHelper().q0(ada.b("/start", os0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
