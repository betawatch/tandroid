// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc b;

    public /* synthetic */ hc(kc kcVar, byte b) {
        this.a = b;
        this.b = kcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kc kcVar = this.b;
        switch (b) {
            case 0:
                kcVar.V0();
                break;
            default:
                qx3 qx3Var = kcVar.f2;
                qx3Var.d.requestFocus();
                nm.J3(qx3Var.d);
                break;
        }
    }
}
