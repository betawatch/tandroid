// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class co0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go0 b;

    public /* synthetic */ co0(go0 go0Var, byte b) {
        this.a = b;
        this.b = go0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        go0 go0Var = this.b;
        switch (b) {
            case 0:
                go0Var.dismiss();
                break;
            default:
                go0Var.onBackPressed();
                break;
        }
    }
}
