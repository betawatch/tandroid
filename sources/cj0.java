// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
