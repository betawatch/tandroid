// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mib b;

    public /* synthetic */ gib(mib mibVar, byte b) {
        this.a = b;
        this.b = mibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mib mibVar = this.b;
        switch (b) {
            case 0:
                mibVar.b();
                break;
            case 1:
                bm.f3(new gib(mibVar, (byte) 0));
                break;
            case 2:
                mibVar.dismiss();
                break;
            default:
                hp9 hp9Var = mibVar.I;
                if (hp9Var != null) {
                    hp9Var.a(null);
                    mibVar.I = null;
                }
                mibVar.dismiss();
                break;
        }
    }
}
