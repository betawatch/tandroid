// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;
    public final /* synthetic */ gq5 c;

    public /* synthetic */ a62(i62 i62Var, gq5 gq5Var, byte b) {
        this.a = b;
        this.b = i62Var;
        this.c = gq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gq5 gq5Var = this.c;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((mo2) gq5Var).x();
                } catch (Exception unused) {
                }
                bm.f3(new a62(i62Var, gq5Var, (byte) 1));
                break;
            default:
                i62Var.j0(gq5Var);
                break;
        }
    }
}
