// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu9 b;
    public final /* synthetic */ yt9 c;

    public /* synthetic */ mt9(cu9 cu9Var, yt9 yt9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = cu9Var;
        this.c = yt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cu9 cu9Var = this.b;
                yt9 yt9Var = this.c;
                ((kpb) cu9Var.e).c(yt9Var.a);
                return;
            case 1:
                cu9 cu9Var2 = this.b;
                yt9 yt9Var2 = this.c;
                ((kpb) cu9Var2.e).c(yt9Var2.a);
                return;
            default:
                cu9 cu9Var3 = this.b;
                yt9 yt9Var3 = this.c;
                zt9 zt9Var = cu9Var3.e;
                long j = yt9Var3.a;
                kpb kpbVar = (kpb) zt9Var;
                synchronized (kpbVar) {
                    kpbVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ mt9(cu9 cu9Var, yt9 yt9Var, int i, byte b) {
        this.a = b;
        this.b = cu9Var;
        this.c = yt9Var;
    }
}
