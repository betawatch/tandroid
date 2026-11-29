// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy5 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ iy5(jy5 jy5Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = jy5Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        jy5 jy5Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new iy5(jy5Var, z2, z, (byte) 1));
                break;
            default:
                jy5Var.setJoinRequest(z2);
                jy5Var.setJoinToSend(z);
                break;
        }
    }
}
