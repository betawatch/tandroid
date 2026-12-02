// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi4 b;

    public /* synthetic */ ih4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                hi4Var.p0();
                break;
            default:
                hi4Var.o0();
                break;
        }
    }
}
