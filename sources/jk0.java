// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ tk0 d;

    public /* synthetic */ jk0(tk0 tk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = tk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        tk0 tk0Var = this.d;
        switch (b) {
            case 0:
                el0 el0Var = tk0Var.p0;
                i3h i3hVar = el0Var.c;
                if (i3hVar == null) {
                    i3hVar = new bl0();
                    el0Var.c = i3hVar;
                }
                i3hVar.a(i, charSequence);
                break;
            default:
                tk0Var.U(i, charSequence);
                break;
        }
    }
}
