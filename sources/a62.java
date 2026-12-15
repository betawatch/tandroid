// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;
    public final /* synthetic */ eq5 c;

    public /* synthetic */ a62(i62 i62Var, eq5 eq5Var, byte b) {
        this.a = b;
        this.b = i62Var;
        this.c = eq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eq5 eq5Var = this.c;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((mo2) eq5Var).x();
                } catch (Exception unused) {
                }
                bm.f3(new a62(i62Var, eq5Var, (byte) 1));
                break;
            default:
                i62Var.j0(eq5Var);
                break;
        }
    }
}
