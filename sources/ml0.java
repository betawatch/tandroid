// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                mhe mheVar = hm0Var.c;
                if (mheVar == null) {
                    mheVar = new em0();
                    hm0Var.c = mheVar;
                }
                mheVar.a(i, charSequence);
                break;
            default:
                wl0Var.U(i, charSequence);
                break;
        }
    }
}
