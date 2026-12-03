// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j06 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ i06(j06 j06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = j06Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        j06 j06Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new i06(j06Var, z2, z, (byte) 1));
                break;
            default:
                j06Var.setJoinRequest(z2);
                j06Var.setJoinToSend(z);
                break;
        }
    }
}
