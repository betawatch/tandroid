// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class nub extends pub {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ nub(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // pub
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                t69 t69Var = (t69) obj;
                t69Var.U = false;
                t69Var.invalidate();
                break;
            case 1:
                jm8 w = ((nvb) obj).w();
                if (w != null) {
                    w.W(true);
                    break;
                }
                break;
            default:
                yg0 yg0Var = (yg0) obj;
                yg0Var.post(new tsb(yg0Var, (byte) 4));
                break;
        }
    }

    @Override // pub
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                t69 t69Var = (t69) obj;
                t69Var.U = true;
                t69Var.invalidate();
                break;
            case 1:
                jm8 w = ((nvb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                ql8 ql8Var = this.f;
                if (ql8Var != null) {
                    ql8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((yg0) obj).setVisibility(0);
                break;
        }
    }
}
