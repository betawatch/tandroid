// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f39 b;
    public final /* synthetic */ int c;

    public /* synthetic */ r29(f39 f39Var, int i, byte b) {
        this.a = b;
        this.b = f39Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        f39 f39Var = this.b;
        switch (b) {
            case 0:
                f39Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = f39Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
