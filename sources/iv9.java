// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv9 b;
    public final /* synthetic */ uv9 c;

    public /* synthetic */ iv9(yv9 yv9Var, uv9 uv9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = yv9Var;
        this.c = uv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yv9 yv9Var = this.b;
                uv9 uv9Var = this.c;
                ((srb) yv9Var.e).c(uv9Var.a);
                return;
            case 1:
                yv9 yv9Var2 = this.b;
                uv9 uv9Var2 = this.c;
                ((srb) yv9Var2.e).c(uv9Var2.a);
                return;
            default:
                yv9 yv9Var3 = this.b;
                uv9 uv9Var3 = this.c;
                vv9 vv9Var = yv9Var3.e;
                long j = uv9Var3.a;
                srb srbVar = (srb) vv9Var;
                synchronized (srbVar) {
                    srbVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ iv9(yv9 yv9Var, uv9 uv9Var, int i, byte b) {
        this.a = b;
        this.b = yv9Var;
        this.c = uv9Var;
    }
}
