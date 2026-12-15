// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class nlb extends plb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ nlb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // plb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                hz8 hz8Var = (hz8) obj;
                hz8Var.R = false;
                hz8Var.invalidate();
                break;
            case 1:
                ef8 w = ((nmb) obj).w();
                if (w != null) {
                    w.W(true);
                    break;
                }
                break;
            default:
                mf0 mf0Var = (mf0) obj;
                mf0Var.post(new x8b((Object) mf0Var, (byte) 23));
                break;
        }
    }

    @Override // plb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                hz8 hz8Var = (hz8) obj;
                hz8Var.R = true;
                hz8Var.invalidate();
                break;
            case 1:
                ef8 w = ((nmb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                ke8 ke8Var = this.f;
                if (ke8Var != null) {
                    ke8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((mf0) obj).setVisibility(0);
                break;
        }
    }
}
