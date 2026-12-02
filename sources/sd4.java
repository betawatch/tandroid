// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class sd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ae4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ sd4(ae4 ae4Var, int i, byte b) {
        this.a = b;
        this.b = ae4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ae4 ae4Var = this.b;
        switch (b) {
            case 0:
                oe4 oe4Var = ae4Var.g0;
                if (oe4Var != null) {
                    oe4Var.b(ae4Var, i);
                }
                ae4Var.g();
                break;
            case 1:
                ae4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                ae4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                ae4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
