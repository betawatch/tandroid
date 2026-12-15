// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ho4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo4 b;
    public final /* synthetic */ kq9 c;

    public /* synthetic */ ho4(mo4 mo4Var, kq9 kq9Var, byte b) {
        this.a = b;
        this.b = mo4Var;
        this.c = kq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kq9 kq9Var = this.c;
        mo4 mo4Var = this.b;
        mo4Var.getClass();
        switch (b) {
            case 0:
                bm.g3(new ho4(mo4Var, kq9Var, (byte) 1), 320L);
                break;
            default:
                kq9Var.a(new sm3(mo4Var, (byte) 9));
                break;
        }
    }
}
