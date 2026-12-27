// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ mh2(uh2 uh2Var, long j, byte b) {
        this.a = b;
        this.b = uh2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                uh2Var.n = j;
                uh2Var.r = true;
                uh2Var.l0();
                break;
            default:
                uh2Var.q0(j);
                break;
        }
    }
}
