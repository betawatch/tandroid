// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class dc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc4 b;
    public final /* synthetic */ jc4 c;

    public /* synthetic */ dc4(kc4 kc4Var, jc4 jc4Var, byte b) {
        this.a = b;
        this.b = kc4Var;
        this.c = jc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jc4 jc4Var = this.c;
        kc4 kc4Var = this.b;
        switch (b) {
            case 0:
                kc4Var.k(jc4Var, null);
                jc4Var.f.freeResources();
                break;
            default:
                jc4Var.l = null;
                kc4Var.H0.remove(jc4Var);
                jc4Var.k = true;
                break;
        }
    }
}
