// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ki0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi0 b;

    public /* synthetic */ ki0(mi0 mi0Var, byte b) {
        this.a = b;
        this.b = mi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mi0 mi0Var = this.b;
        switch (b) {
            case 0:
                mi0Var.a(null, false);
                break;
            default:
                mi0Var.b(true);
                break;
        }
    }
}
