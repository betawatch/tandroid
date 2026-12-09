// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d26 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ c26(d26 d26Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = d26Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        d26 d26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new c26(d26Var, z2, z, (byte) 1));
                break;
            default:
                d26Var.setJoinRequest(z2);
                d26Var.setJoinToSend(z);
                break;
        }
    }
}
