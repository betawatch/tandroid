// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;
    public final /* synthetic */ ay4 c;

    public /* synthetic */ rua(sxa sxaVar, ay4 ay4Var, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = ay4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ay4 ay4Var = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                if (ay4Var != null) {
                    ay4Var.dismiss();
                    sxaVar.O0 = true;
                }
                sxaVar.dismiss();
                break;
            default:
                if (ay4Var != null) {
                    ay4Var.dismiss();
                    sxaVar.O0 = true;
                }
                sxaVar.dismiss();
                break;
        }
    }
}
