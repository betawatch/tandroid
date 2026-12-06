// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku5 b;
    public final /* synthetic */ z78 c;

    public /* synthetic */ iu5(ku5 ku5Var, z78 z78Var, byte b) {
        this.a = b;
        this.b = ku5Var;
        this.c = z78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z78 z78Var = this.c;
        ku5 ku5Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new iu5(ku5Var, z78Var, (byte) 1));
                break;
            default:
                ku5Var.i = z78Var.a;
                break;
        }
    }
}
