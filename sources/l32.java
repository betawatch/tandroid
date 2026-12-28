// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l32 implements ew3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // ew3
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                o32 o32Var = (o32) obj;
                o32Var.w = null;
                if (!z) {
                    o32Var.f = f3;
                    o32Var.c();
                    break;
                } else {
                    o32Var.h = f3;
                    break;
                }
            case 1:
                jz9 jz9Var = (jz9) obj;
                kz9 kz9Var = jz9Var.S;
                if (kz9Var.o0 == xxaVar) {
                    kz9Var.o0 = null;
                    if (!z) {
                        jz9Var.k(f3);
                        break;
                    }
                }
                break;
            default:
                xjb xjbVar = (xjb) obj;
                if (!z) {
                    xjbVar.Q0.setTranslationY(f3);
                    xjbVar.Q0.O = false;
                    xjbVar.s2 = null;
                    xjbVar.t2 = null;
                    break;
                }
                break;
        }
    }
}
