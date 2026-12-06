// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class li9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni9 b;

    public /* synthetic */ li9(ni9 ni9Var, byte b) {
        this.a = b;
        this.b = ni9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni9 ni9Var = this.b;
        switch (b) {
            case 0:
                int i = ni9Var.a;
                oi9 oi9Var = ni9Var.w;
                if (i != 0) {
                    oi9Var.onBackPressed();
                    break;
                } else {
                    oi9Var.dismiss();
                    break;
                }
            default:
                ul.G3(ni9Var.n.d);
                break;
        }
    }
}
