// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                v0g v0gVar = em0Var.c;
                if (v0gVar == null) {
                    v0gVar = new bm0();
                    em0Var.c = v0gVar;
                }
                v0gVar.a(i, charSequence);
                break;
            default:
                tl0Var.U(i, charSequence);
                break;
        }
    }
}
