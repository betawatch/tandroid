// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a98 b;

    public /* synthetic */ p88(a98 a98Var, byte b) {
        this.a = b;
        this.b = a98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a98 a98Var = this.b;
        switch (b) {
            case 0:
                if (a98Var.H) {
                    a98Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                a98Var.h();
                break;
            default:
                int i = a98.r0;
                a98Var.h();
                break;
        }
    }
}
