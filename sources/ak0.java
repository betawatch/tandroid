// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ak0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ kk0 d;

    public /* synthetic */ ak0(kk0 kk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = kk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        kk0 kk0Var = this.d;
        switch (b) {
            case 0:
                vk0 vk0Var = kk0Var.m0;
                i7e i7eVar = vk0Var.c;
                if (i7eVar == null) {
                    i7eVar = new sk0();
                    vk0Var.c = i7eVar;
                }
                i7eVar.a(i, charSequence);
                break;
            default:
                kk0Var.U(i, charSequence);
                break;
        }
    }
}
