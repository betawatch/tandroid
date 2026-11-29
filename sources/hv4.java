// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv4 b;

    public /* synthetic */ hv4(kv4 kv4Var, byte b) {
        this.a = b;
        this.b = kv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kv4 kv4Var = this.b;
        switch (b) {
            case 0:
                kv4Var.dismiss();
                break;
            default:
                kv4Var.F0();
                break;
        }
    }
}
