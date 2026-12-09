// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y48 b;
    public final /* synthetic */ nx9 c;

    public /* synthetic */ c48(y48 y48Var, nx9 nx9Var, byte b) {
        this.a = b;
        this.b = y48Var;
        this.c = nx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nx9 nx9Var = this.c;
        y48 y48Var = this.b;
        switch (b) {
            case 0:
                y48Var.x0(nx9Var, true);
                break;
            default:
                y48Var.v0(nx9Var);
                break;
        }
    }
}
