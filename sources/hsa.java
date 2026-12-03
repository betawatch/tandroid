// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hsa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ osa b;

    public /* synthetic */ hsa(osa osaVar, byte b) {
        this.a = b;
        this.b = osaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        osa osaVar = this.b;
        switch (b) {
            case 0:
                osaVar.F();
                break;
            default:
                osaVar.X();
                break;
        }
    }
}
