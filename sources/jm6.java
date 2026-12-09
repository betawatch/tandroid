// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jm6(rm6 rm6Var, int i, byte b) {
        this.a = b;
        this.b = rm6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rm6 rm6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new jm6(rm6Var, i, (byte) 1));
                break;
            case 1:
                rm6Var.z(i);
                break;
            default:
                rm6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
