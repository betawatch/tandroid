// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hpa implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsa b;

    public /* synthetic */ hpa(qsa qsaVar, byte b) {
        this.a = b;
        this.b = qsaVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        ty9 ty9Var;
        byte b = this.a;
        qsa qsaVar = this.b;
        vfb vfbVar = (vfb) obj;
        switch (b) {
            case 0:
                qsaVar.getClass();
                ty9Var = new ty9(qsaVar, vfbVar, (byte) 29);
                break;
            default:
                int[] iArr = qsa.y2;
                ty9Var = new ty9(qsaVar, vfbVar, (byte) 29);
                break;
        }
        bm.g3(ty9Var, 100L);
    }
}
