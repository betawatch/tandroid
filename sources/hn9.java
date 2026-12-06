// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class hn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;

    public /* synthetic */ hn9(yn9 yn9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.G0();
                break;
            case 1:
                if (yn9Var.L0 != 0) {
                    yn9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (yn9Var.L0 != 1) {
                    yn9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (yn9Var.L0 != 2) {
                    yn9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                yn9Var.n0();
                break;
            case 5:
                yn9Var.w0(2147483646, 0, true);
                kb7 kb7Var = yn9Var.P0;
                if (kb7Var != null) {
                    kb7Var.f(false);
                    yn9Var.P0 = null;
                    break;
                }
                break;
            default:
                yn9Var.w0(0, 0, false);
                kb7 kb7Var2 = yn9Var.P0;
                if (kb7Var2 != null) {
                    kb7Var2.f(true);
                    yn9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
