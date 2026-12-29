// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class si6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz5 b;
    public final /* synthetic */ bj6 c;

    public /* synthetic */ si6(hz5 hz5Var, bj6 bj6Var, byte b) {
        this.a = b;
        this.b = hz5Var;
        this.c = bj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bj6 bj6Var = this.c;
        hz5 hz5Var = this.b;
        switch (b) {
            case 0:
                hz5Var.run();
                bj6Var.a();
                break;
            default:
                hz5Var.run();
                bj6Var.a();
                break;
        }
    }
}
