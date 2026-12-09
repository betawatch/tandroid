// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ qw7(cx7 cx7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cx7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        cx7 cx7Var = this.b;
        switch (b) {
            case 0:
                cx7Var.G = j2;
                cx7Var.H = j;
                break;
            default:
                cx7Var.i(j2, j);
                break;
        }
    }
}
