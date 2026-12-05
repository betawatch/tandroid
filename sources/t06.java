// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u06 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ t06(u06 u06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = u06Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        u06 u06Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new t06(u06Var, z2, z, (byte) 1));
                break;
            default:
                u06Var.setJoinRequest(z2);
                u06Var.setJoinToSend(z);
                break;
        }
    }
}
