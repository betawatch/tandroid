// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp0 b;
    public final /* synthetic */ t49 c;

    public /* synthetic */ d59(jp0 jp0Var, t49 t49Var, byte b) {
        this.a = b;
        this.b = jp0Var;
        this.c = t49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t49 t49Var = this.c;
        jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new d59(jp0Var, t49Var, (byte) 1));
                break;
            default:
                jp0Var.removeView(t49Var);
                break;
        }
    }
}
