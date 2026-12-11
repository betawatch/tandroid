// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class sn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko9 b;

    public /* synthetic */ sn9(ko9 ko9Var, byte b) {
        this.a = b;
        this.b = ko9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ko9 ko9Var = this.b;
        switch (b) {
            case 0:
                ko9Var.H0();
                break;
            case 1:
                if (ko9Var.L0 != 0) {
                    ko9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (ko9Var.L0 != 1) {
                    ko9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (ko9Var.L0 != 2) {
                    ko9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                ko9Var.o0();
                break;
            case 5:
                ko9Var.x0(2147483646, 0, true);
                dc7 dc7Var = ko9Var.P0;
                if (dc7Var != null) {
                    dc7Var.f(false);
                    ko9Var.P0 = null;
                    break;
                }
                break;
            default:
                ko9Var.x0(0, 0, false);
                dc7 dc7Var2 = ko9Var.P0;
                if (dc7Var2 != null) {
                    dc7Var2.f(true);
                    ko9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
