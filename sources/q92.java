// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ q92(na2 na2Var, int i, byte b) {
        this.a = b;
        this.b = na2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        na2 na2Var = this.b;
        switch (b) {
            case 0:
                na2Var.w0(i, null);
                break;
            case 1:
                na2Var.s0(i);
                break;
            default:
                na2Var.w0(i, null);
                break;
        }
    }
}
