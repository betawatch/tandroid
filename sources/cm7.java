// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em7 b;

    public /* synthetic */ cm7(em7 em7Var, byte b) {
        this.a = b;
        this.b = em7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        em7 em7Var = this.b;
        switch (b) {
            case 0:
                em7Var.z();
                break;
            case 1:
                em7Var.a();
                break;
            default:
                em7Var.o(true);
                break;
        }
    }
}
