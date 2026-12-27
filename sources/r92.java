// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ r92(oa2 oa2Var, int i, byte b) {
        this.a = b;
        this.b = oa2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.w0(i, null);
                break;
            case 1:
                oa2Var.s0(i);
                break;
            default:
                oa2Var.w0(i, null);
                break;
        }
    }
}
