// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c31 extends so4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ c31(byte b) {
        this.a = b;
    }

    @Override // so4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((i31) obj).inOutOffset;
            case 1:
                return ((aq6) obj).O;
            default:
                return ((aq6) obj).N;
        }
    }

    @Override // so4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((i31) obj).setInOutOffset(f);
                break;
            case 1:
                aq6 aq6Var = (aq6) obj;
                aq6Var.O = f;
                aq6Var.invalidate();
                break;
            default:
                aq6 aq6Var2 = (aq6) obj;
                aq6Var2.N = f;
                aq6Var2.invalidate();
                break;
        }
    }
}
