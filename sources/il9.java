// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class il9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl9 b;

    public /* synthetic */ il9(nl9 nl9Var, byte b) {
        this.a = b;
        this.b = nl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                mo9 mo9Var = nl9Var.M2;
                if (mo9Var != null && nl9Var.g2 != null) {
                    nl9Var.N2 = true;
                    mo9Var.b().a.m(false);
                    try {
                        nl9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((xm9) nl9Var.g2).a(nl9Var, nl9Var.M2, true);
                    break;
                }
                break;
            case 1:
                nl9Var.L();
                break;
            default:
                nl9Var.Q();
                break;
        }
    }
}
