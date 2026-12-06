// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm3 b;

    public /* synthetic */ pl6(cm3 cm3Var, byte b) {
        this.a = b;
        this.b = cm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cm3 cm3Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new pl6(cm3Var, (byte) 1));
                break;
            default:
                cm3Var.a("CANCELLED");
                break;
        }
    }
}
