// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok9 b;

    public /* synthetic */ lk9(ok9 ok9Var, byte b) {
        this.a = b;
        this.b = ok9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ok9 ok9Var = this.b;
        switch (b) {
            case 0:
                ok9Var.T0();
                break;
            default:
                ok9Var.Z1.O(true);
                ul.f3(new lk9(ok9Var, (byte) 0), 150L);
                break;
        }
    }
}
