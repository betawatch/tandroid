// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class q25 implements gw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t25 b;

    public /* synthetic */ q25(t25 t25Var, byte b) {
        this.a = b;
        this.b = t25Var;
    }

    @Override // gw3
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        t25 t25Var = this.b;
        switch (b) {
            case 0:
                t25Var.b(f / 1000.0f);
                break;
            default:
                t25Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
