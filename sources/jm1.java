// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ jm1(ku1 ku1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.fa(j2, j);
                break;
            default:
                ku1Var.D9(j2, j);
                break;
        }
    }
}
