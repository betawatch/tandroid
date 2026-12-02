// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d00 b;

    public /* synthetic */ tz(d00 d00Var, byte b) {
        this.a = b;
        this.b = d00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d00 d00Var = this.b;
        switch (b) {
            case 0:
                d00Var.onBackPressed();
                break;
            default:
                d00Var.V0();
                break;
        }
    }
}
