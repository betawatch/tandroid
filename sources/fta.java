// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rta b;

    public /* synthetic */ fta(rta rtaVar, byte b) {
        this.a = b;
        this.b = rtaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rta rtaVar = this.b;
        switch (b) {
            case 0:
                rtaVar.j0();
                break;
            case 1:
                k31.u(rtaVar.getParentActivity(), uo6.M0(2131752077, null));
                break;
            default:
                rtaVar.c.j3.O(true);
                break;
        }
    }
}
