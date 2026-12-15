// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e85 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmc b;

    public /* synthetic */ e85(qmc qmcVar, byte b) {
        this.a = b;
        this.b = qmcVar;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a((y85) obj, (String) obj2);
                break;
            default:
                qmcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
