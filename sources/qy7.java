// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz7 b;
    public final /* synthetic */ hs9 c;

    public /* synthetic */ qy7(mz7 mz7Var, hs9 hs9Var, byte b) {
        this.a = b;
        this.b = mz7Var;
        this.c = hs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs9 hs9Var = this.c;
        mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                mz7Var.C0(hs9Var, true);
                break;
            default:
                mz7Var.B0(hs9Var);
                break;
        }
    }
}
