// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ml0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ wl0 d;

    public /* synthetic */ ml0(wl0 wl0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = wl0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        wl0 wl0Var = this.d;
        switch (b) {
            case 0:
                hm0 hm0Var = wl0Var.p0;
                gge ggeVar = hm0Var.c;
                if (ggeVar == null) {
                    ggeVar = new em0();
                    hm0Var.c = ggeVar;
                }
                ggeVar.a(i, charSequence);
                break;
            default:
                wl0Var.U(i, charSequence);
                break;
        }
    }
}
