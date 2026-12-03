// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l06 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ j06(l06 l06Var, boolean z, byte b) {
        this.a = b;
        this.b = l06Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        l06 l06Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new j06(l06Var, z, (byte) 1));
                break;
            default:
                l06Var.setJoinRequest(z);
                break;
        }
    }
}
