// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ hf2(pf2 pf2Var, long j, byte b) {
        this.a = b;
        this.b = pf2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        pf2 pf2Var = this.b;
        switch (b) {
            case 0:
                pf2Var.n = j;
                pf2Var.r = true;
                pf2Var.d0();
                break;
            default:
                pf2Var.i0(j);
                break;
        }
    }
}
