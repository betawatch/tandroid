// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ jn1(kw1 kw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.U9(j2, j);
                break;
            default:
                kw1Var.s9(j2, j);
                break;
        }
    }
}
