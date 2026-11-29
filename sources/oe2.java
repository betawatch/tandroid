// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ oe2(we2 we2Var, long j, byte b) {
        this.a = b;
        this.b = we2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        we2 we2Var = this.b;
        switch (b) {
            case 0:
                we2Var.n = j;
                we2Var.r = true;
                we2Var.d0();
                break;
            default:
                we2Var.i0(j);
                break;
        }
    }
}
