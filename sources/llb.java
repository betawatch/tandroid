// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class llb extends nlb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ llb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // nlb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                p09 p09Var = (p09) obj;
                p09Var.U = false;
                p09Var.invalidate();
                break;
            case 1:
                tg8 x = ((lmb) obj).x();
                if (x != null) {
                    x.W(true);
                    break;
                }
                break;
            default:
                cg0 cg0Var = (cg0) obj;
                cg0Var.post(new vib(cg0Var, (byte) 7));
                break;
        }
    }

    @Override // nlb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                p09 p09Var = (p09) obj;
                p09Var.U = true;
                p09Var.invalidate();
                break;
            case 1:
                tg8 x = ((lmb) obj).x();
                if (x != null) {
                    x.W(false);
                }
                ag8 ag8Var = this.f;
                if (ag8Var != null) {
                    ag8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((cg0) obj).setVisibility(0);
                break;
        }
    }
}
