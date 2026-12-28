// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tcb b;

    public /* synthetic */ gcb(tcb tcbVar, byte b) {
        this.a = b;
        this.b = tcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tcb tcbVar = this.b;
        switch (b) {
            case 0:
                tcbVar.m1.f();
                break;
            case 1:
                tcbVar.m1.f();
                break;
            case 2:
                tcbVar.dismiss();
                sy6.e0(tcbVar.a).j2(tcbVar.getContext(), tcbVar.L1, 1, tcbVar.E1, false, false);
                break;
            case 3:
                gj7.w1(tcbVar.a).O3("stickers", tcbVar.E1, 1, null);
                break;
            default:
                tcbVar.dismiss();
                sy6.e0(tcbVar.a).j2(tcbVar.getContext(), tcbVar.L1, 1, tcbVar.E1, false, false);
                break;
        }
    }
}
