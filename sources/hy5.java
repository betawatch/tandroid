// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ hy5(jy5 jy5Var, boolean z, byte b) {
        this.a = b;
        this.b = jy5Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        jy5 jy5Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new hy5(jy5Var, z, (byte) 1));
                break;
            default:
                jy5Var.setJoinRequest(z);
                break;
        }
    }
}
