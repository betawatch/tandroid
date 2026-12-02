// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                os0Var.getSendMessagesHelper().q0(bda.b("/start", os0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
