// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ qm1(wu1 wu1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.fa(j2, j);
                break;
            default:
                wu1Var.D9(j2, j);
                break;
        }
    }
}
