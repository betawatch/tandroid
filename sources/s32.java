// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s32 implements pv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // pv3
    public final void a(mza mzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                v32 v32Var = (v32) obj;
                v32Var.w = null;
                if (!z) {
                    v32Var.f = f3;
                    v32Var.c();
                    break;
                } else {
                    v32Var.h = f3;
                    break;
                }
            case 1:
                b0a b0aVar = (b0a) obj;
                c0a c0aVar = b0aVar.P;
                if (c0aVar.l0 == mzaVar) {
                    c0aVar.l0 = null;
                    if (!z) {
                        b0aVar.k(f3);
                        break;
                    }
                }
                break;
            default:
                ulb ulbVar = (ulb) obj;
                if (!z) {
                    ulbVar.N0.setTranslationY(f3);
                    ulbVar.N0.L = false;
                    ulbVar.p2 = null;
                    ulbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
