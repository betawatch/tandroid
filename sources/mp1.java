// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oz b;

    public /* synthetic */ mp1(oz ozVar, byte b) {
        this.a = b;
        this.b = ozVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oz ozVar = this.b;
        switch (b) {
            case 0:
                ol.F3(ozVar);
                break;
            default:
                cm8 cm8Var = (cm8) ozVar.g2;
                ld2 ld2Var = cm8Var.n;
                if (ld2Var != null && ld2Var.getDelegate() != null) {
                    cm8Var.n.getDelegate().l1(cm8Var.n, false);
                    break;
                }
                break;
        }
    }
}
