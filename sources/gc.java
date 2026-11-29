// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc b;

    public /* synthetic */ gc(kc kcVar, byte b) {
        this.a = b;
        this.b = kcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kc kcVar = this.b;
        switch (b) {
            case 0:
                kcVar.a1();
                break;
            default:
                iv3 iv3Var = kcVar.g2;
                iv3Var.d.requestFocus();
                hm.E3(iv3Var.d);
                break;
        }
    }
}
