// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia1 b;

    public /* synthetic */ l91(ia1 ia1Var, byte b) {
        this.a = b;
        this.b = ia1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ia1 ia1Var = this.b;
        switch (b) {
            case 0:
                ia1Var.l0(false);
                break;
            default:
                ia1Var.c0();
                break;
        }
    }
}
