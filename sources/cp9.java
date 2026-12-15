// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up9 b;

    public /* synthetic */ cp9(up9 up9Var, byte b) {
        this.a = b;
        this.b = up9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        up9 up9Var = this.b;
        switch (b) {
            case 0:
                up9Var.H0();
                break;
            case 1:
                if (up9Var.L0 != 0) {
                    up9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (up9Var.L0 != 1) {
                    up9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (up9Var.L0 != 2) {
                    up9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                up9Var.o0();
                break;
            case 5:
                up9Var.x0(2147483646, 0, true);
                cd7 cd7Var = up9Var.P0;
                if (cd7Var != null) {
                    cd7Var.f(false);
                    up9Var.P0 = null;
                    break;
                }
                break;
            default:
                up9Var.x0(0, 0, false);
                cd7 cd7Var2 = up9Var.P0;
                if (cd7Var2 != null) {
                    cd7Var2.f(true);
                    up9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
