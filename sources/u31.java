// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a31 b;

    public /* synthetic */ u31(a31 a31Var, byte b) {
        this.a = b;
        this.b = a31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a31 a31Var = this.b;
        switch (b) {
            case 0:
                a31Var.performHapticFeedback(3, 2);
                break;
            default:
                a31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
