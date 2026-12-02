// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
