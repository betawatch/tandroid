// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ne7(lv2 lv2Var, int i, byte b) {
        this.a = b;
        this.b = lv2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lv2 lv2Var = this.b;
        switch (b) {
            case 0:
                lv2Var.accept(Integer.valueOf(i));
                break;
            default:
                lv2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
