// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j06 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ h06(j06 j06Var, boolean z, byte b) {
        this.a = b;
        this.b = j06Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        j06 j06Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new h06(j06Var, z, (byte) 1));
                break;
            default:
                j06Var.setJoinRequest(z);
                break;
        }
    }
}
