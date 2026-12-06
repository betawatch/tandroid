// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class j78 implements td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n78 b;

    public /* synthetic */ j78(n78 n78Var, byte b) {
        this.a = b;
        this.b = n78Var;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        n78 n78Var = this.b;
        switch (b) {
            case 0:
                n78Var.c(true);
                n78Var.R.N1(null, 0, true);
                break;
            default:
                n78Var.c(true);
                n78Var.R.finishFragment();
                break;
        }
    }
}
