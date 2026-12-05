// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz4 implements uu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz4 b;

    public /* synthetic */ oz4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override // uu3
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                rz4Var.b(f / 1000.0f);
                break;
            default:
                rz4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
