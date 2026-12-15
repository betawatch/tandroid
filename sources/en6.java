// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ en6(mn6 mn6Var, int i, byte b) {
        this.a = b;
        this.b = mn6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new en6(mn6Var, i, (byte) 1));
                break;
            case 1:
                mn6Var.z(i);
                break;
            default:
                mn6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
