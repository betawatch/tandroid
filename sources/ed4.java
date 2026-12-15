// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd4 b;

    public /* synthetic */ ed4(jd4 jd4Var, byte b) {
        this.a = b;
        this.b = jd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        jd4 jd4Var = this.b;
        switch (b) {
            case 0:
                jd4Var.U = false;
                jd4Var.T = true;
                jd4Var.g();
                break;
            default:
                jd4Var.post(new ed4(jd4Var, b2));
                break;
        }
    }
}
