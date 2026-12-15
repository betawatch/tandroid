// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                i4e i4eVar = wk0Var.c;
                if (i4eVar == null) {
                    i4eVar = new tk0();
                    wk0Var.c = i4eVar;
                }
                i4eVar.a(i, charSequence);
                break;
            default:
                lk0Var.U(i, charSequence);
                break;
        }
    }
}
