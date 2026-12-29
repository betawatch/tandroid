// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ jn1(yv1 yv1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.fa(j2, j);
                break;
            default:
                yv1Var.D9(j2, j);
                break;
        }
    }
}
