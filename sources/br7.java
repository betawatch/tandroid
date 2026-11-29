// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class br7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ br7(nr7 nr7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = nr7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        nr7 nr7Var = this.b;
        switch (b) {
            case 0:
                nr7Var.G = j2;
                nr7Var.H = j;
                break;
            default:
                nr7Var.i(j2, j);
                break;
        }
    }
}
