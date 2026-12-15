// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class toa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsa b;
    public final /* synthetic */ int c;

    public /* synthetic */ toa(qsa qsaVar, int i, byte b) {
        this.a = b;
        this.b = qsaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                qsaVar.Y0(i, qsaVar.m1, qsaVar.y1);
                break;
            case 1:
                qsaVar.r1(i, false);
                break;
            case 2:
                qsaVar.s1(i);
                break;
            case 3:
                qsaVar.Z0(i, qsaVar.m1, qsaVar.y1);
                break;
            default:
                qsaVar.s1(i);
                break;
        }
    }
}
