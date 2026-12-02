// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa1 b;

    public /* synthetic */ ma1(oa1 oa1Var, byte b) {
        this.a = b;
        this.b = oa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oa1 oa1Var = this.b;
        switch (b) {
            case 0:
                oa1Var.x = false;
                oa1Var.c();
                break;
            default:
                oa1Var.a.setVisibility(4);
                break;
        }
    }
}
