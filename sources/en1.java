// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vz9 b;

    public /* synthetic */ en1(vz9 vz9Var, byte b) {
        this.a = b;
        this.b = vz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vz9 vz9Var = this.b;
        switch (b) {
            case 0:
                if (!vz9Var.N) {
                    vz9Var.N = true;
                    vz9Var.a(new en1(vz9Var, (byte) 2), false);
                    vz9Var.s.invalidate();
                    break;
                }
                break;
            case 1:
                vz9Var.dismiss();
                break;
            case 2:
                vz9Var.getClass();
                ol.d3(new en1(vz9Var, (byte) 4));
                break;
            case 3:
                ol.d3(new en1(vz9Var, (byte) 5));
                break;
            case 4:
                vz9Var.c();
                break;
            default:
                vz9Var.b();
                break;
        }
    }
}
