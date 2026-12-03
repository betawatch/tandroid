// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ zj0 d;

    public /* synthetic */ pj0(zj0 zj0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = zj0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        zj0 zj0Var = this.d;
        switch (b) {
            case 0:
                kk0 kk0Var = zj0Var.m0;
                wzd wzdVar = kk0Var.c;
                if (wzdVar == null) {
                    wzdVar = new hk0();
                    kk0Var.c = wzdVar;
                }
                wzdVar.a(i, charSequence);
                break;
            default:
                zj0Var.U(i, charSequence);
                break;
        }
    }
}
