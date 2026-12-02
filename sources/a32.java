// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a32 implements xt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // xt3
    public final void a(uua uuaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                d32 d32Var = (d32) obj;
                d32Var.w = null;
                if (!z) {
                    d32Var.f = f3;
                    d32Var.c();
                    break;
                } else {
                    d32Var.h = f3;
                    break;
                }
            case 1:
                xv9 xv9Var = (xv9) obj;
                yv9 yv9Var = xv9Var.P;
                if (yv9Var.l0 == uuaVar) {
                    yv9Var.l0 = null;
                    if (!z) {
                        xv9Var.k(f3);
                        break;
                    }
                }
                break;
            default:
                vgb vgbVar = (vgb) obj;
                if (!z) {
                    vgbVar.N0.setTranslationY(f3);
                    vgbVar.N0.L = false;
                    vgbVar.p2 = null;
                    vgbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
