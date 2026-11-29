// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox4 implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx4 b;

    public /* synthetic */ ox4(rx4 rx4Var, byte b) {
        this.a = b;
        this.b = rx4Var;
    }

    @Override // zt3
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        rx4 rx4Var = this.b;
        switch (b) {
            case 0:
                rx4Var.b(f / 1000.0f);
                break;
            default:
                rx4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
