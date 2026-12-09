// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx9 b;
    public final /* synthetic */ bx9 c;

    public /* synthetic */ pw9(fx9 fx9Var, bx9 bx9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = fx9Var;
        this.c = bx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fx9 fx9Var = this.b;
                bx9 bx9Var = this.c;
                ((vsb) fx9Var.e).c(bx9Var.a);
                return;
            case 1:
                fx9 fx9Var2 = this.b;
                bx9 bx9Var2 = this.c;
                ((vsb) fx9Var2.e).c(bx9Var2.a);
                return;
            default:
                fx9 fx9Var3 = this.b;
                bx9 bx9Var3 = this.c;
                cx9 cx9Var = fx9Var3.e;
                long j = bx9Var3.a;
                vsb vsbVar = (vsb) cx9Var;
                synchronized (vsbVar) {
                    vsbVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ pw9(fx9 fx9Var, bx9 bx9Var, int i, byte b) {
        this.a = b;
        this.b = fx9Var;
        this.c = bx9Var;
    }
}
