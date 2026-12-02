// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class cj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ mj0 d;

    public /* synthetic */ cj0(mj0 mj0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = mj0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        mj0 mj0Var = this.d;
        switch (b) {
            case 0:
                xj0 xj0Var = mj0Var.m0;
                wyd wydVar = xj0Var.c;
                if (wydVar == null) {
                    wydVar = new uj0();
                    xj0Var.c = wydVar;
                }
                wydVar.a(i, charSequence);
                break;
            default:
                mj0Var.U(i, charSequence);
                break;
        }
    }
}
