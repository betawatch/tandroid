// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class v28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;
    public final /* synthetic */ rw9 c;

    public /* synthetic */ v28(q38 q38Var, rw9 rw9Var, byte b) {
        this.a = b;
        this.b = q38Var;
        this.c = rw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rw9 rw9Var = this.c;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.x0(rw9Var, true);
                break;
            default:
                q38Var.v0(rw9Var);
                break;
        }
    }
}
