// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk2 b;

    public /* synthetic */ rj2(qk2 qk2Var, byte b) {
        this.a = b;
        this.b = qk2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qk2 qk2Var = this.b;
        switch (b) {
            case 0:
                qk2Var.C0();
                break;
            default:
                qk2Var.getMessagesController().i3(0, qk2Var.Q, true);
                break;
        }
    }
}
