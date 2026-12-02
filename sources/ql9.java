// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ql9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hm9 b;

    public /* synthetic */ ql9(hm9 hm9Var, byte b) {
        this.a = b;
        this.b = hm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                hm9Var.G0();
                break;
            case 1:
                if (hm9Var.L0 != 0) {
                    hm9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (hm9Var.L0 != 1) {
                    hm9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (hm9Var.L0 != 2) {
                    hm9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                hm9Var.n0();
                break;
            case 5:
                hm9Var.w0(2147483646, 0, true);
                ta7 ta7Var = hm9Var.P0;
                if (ta7Var != null) {
                    ta7Var.f(false);
                    hm9Var.P0 = null;
                    break;
                }
                break;
            default:
                hm9Var.w0(0, 0, false);
                ta7 ta7Var2 = hm9Var.P0;
                if (ta7Var2 != null) {
                    ta7Var2.f(true);
                    hm9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
