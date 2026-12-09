// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class c55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b14 b;
    public final /* synthetic */ int c;

    public /* synthetic */ c55(b14 b14Var, int i, byte b) {
        this.a = b;
        this.b = b14Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        b14 b14Var = this.b;
        switch (b) {
            case 0:
                b27 b27Var = ((e55) ((xo3) b14Var.f).d).d;
                if (b27Var != null) {
                    b27Var.j(i);
                    break;
                }
                break;
            default:
                b27 b27Var2 = ((e55) ((xo3) b14Var.f).d).d;
                if (b27Var2 != null) {
                    b27Var2.k(i);
                    break;
                }
                break;
        }
    }
}
