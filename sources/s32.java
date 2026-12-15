// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s32 implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // qv3
    public final void a(pza pzaVar, boolean z, float f, float f2) {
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
                e0a e0aVar = (e0a) obj;
                f0a f0aVar = e0aVar.P;
                if (f0aVar.l0 == pzaVar) {
                    f0aVar.l0 = null;
                    if (!z) {
                        e0aVar.k(f3);
                        break;
                    }
                }
                break;
            default:
                zlb zlbVar = (zlb) obj;
                if (!z) {
                    zlbVar.N0.setTranslationY(f3);
                    zlbVar.N0.L = false;
                    zlbVar.p2 = null;
                    zlbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
