// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n36 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ l36(n36 n36Var, boolean z, byte b) {
        this.a = b;
        this.b = n36Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        n36 n36Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new l36(n36Var, z, (byte) 1));
                break;
            default:
                n36Var.setJoinRequest(z);
                break;
        }
    }
}
