// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er8 b;

    public /* synthetic */ cr8(er8 er8Var, byte b) {
        this.a = b;
        this.b = er8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        er8 er8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + er8Var.L2;
                jl3 jl3Var = new jl3(of4.l(3, "onlySelect", "dialogsType", true));
                jl3Var.H2 = new ga8(er8Var, str, (byte) 14);
                er8Var.q1.presentFragment(jl3Var);
                er8Var.dismiss();
                break;
            default:
                sq8 sq8Var = new sq8(er8Var.q1, zhf.w0, null, null, null, er8Var.K0);
                sq8Var.D2 = true;
                sq8Var.E2 = true;
                sq8Var.W1 = true;
                er8Var.q1.showDialog(sq8Var);
                break;
        }
    }
}
