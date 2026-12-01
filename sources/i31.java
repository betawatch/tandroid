// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o21 b;

    public /* synthetic */ i31(o21 o21Var, byte b) {
        this.a = b;
        this.b = o21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o21 o21Var = this.b;
        switch (b) {
            case 0:
                o21Var.performHapticFeedback(3, 2);
                break;
            default:
                o21Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
