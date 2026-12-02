// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz9 b;

    public /* synthetic */ en1(wz9 wz9Var, byte b) {
        this.a = b;
        this.b = wz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wz9 wz9Var = this.b;
        switch (b) {
            case 0:
                if (!wz9Var.N) {
                    wz9Var.N = true;
                    wz9Var.a(new en1(wz9Var, (byte) 2), false);
                    wz9Var.s.invalidate();
                    break;
                }
                break;
            case 1:
                wz9Var.dismiss();
                break;
            case 2:
                wz9Var.getClass();
                ol.d3(new en1(wz9Var, (byte) 4));
                break;
            case 3:
                ol.d3(new en1(wz9Var, (byte) 5));
                break;
            case 4:
                wz9Var.c();
                break;
            default:
                wz9Var.b();
                break;
        }
    }
}
