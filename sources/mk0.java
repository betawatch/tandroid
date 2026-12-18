// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ wk0 d;

    public /* synthetic */ mk0(wk0 wk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = wk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        wk0 wk0Var = this.d;
        switch (b) {
            case 0:
                hl0 hl0Var = wk0Var.p0;
                wee weeVar = hl0Var.c;
                if (weeVar == null) {
                    weeVar = new el0();
                    hl0Var.c = weeVar;
                }
                weeVar.a(i, charSequence);
                break;
            default:
                wk0Var.U(i, charSequence);
                break;
        }
    }
}
