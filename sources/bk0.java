// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ lk0 d;

    public /* synthetic */ bk0(lk0 lk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = lk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        lk0 lk0Var = this.d;
        switch (b) {
            case 0:
                wk0 wk0Var = lk0Var.m0;
                e4e e4eVar = wk0Var.c;
                if (e4eVar == null) {
                    e4eVar = new tk0();
                    wk0Var.c = e4eVar;
                }
                e4eVar.a(i, charSequence);
                break;
            default:
                lk0Var.U(i, charSequence);
                break;
        }
    }
}
