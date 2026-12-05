// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u06 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ s06(u06 u06Var, boolean z, byte b) {
        this.a = b;
        this.b = u06Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        u06 u06Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new s06(u06Var, z, (byte) 1));
                break;
            default:
                u06Var.setJoinRequest(z);
                break;
        }
    }
}
