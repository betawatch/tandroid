// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp3 b;

    public /* synthetic */ ap3(jp3 jp3Var, byte b) {
        this.a = b;
        this.b = jp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jp3 jp3Var = this.b;
        switch (b) {
            case 0:
                jp3Var.d(null);
                break;
            case 1:
                jp3Var.g = true;
                jp3Var.d(null);
                break;
            case 2:
                jp3Var.d(null);
                break;
            default:
                jp3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
