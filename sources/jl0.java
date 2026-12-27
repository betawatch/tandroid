// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jl0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ tl0 d;

    public /* synthetic */ jl0(tl0 tl0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = tl0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        tl0 tl0Var = this.d;
        switch (b) {
            case 0:
                em0 em0Var = tl0Var.p0;
                kzf kzfVar = em0Var.c;
                if (kzfVar == null) {
                    kzfVar = new bm0();
                    em0Var.c = kzfVar;
                }
                kzfVar.a(i, charSequence);
                break;
            default:
                tl0Var.U(i, charSequence);
                break;
        }
    }
}
