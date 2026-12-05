// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class uib extends wib {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ uib(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // wib
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                yw8 yw8Var = (yw8) obj;
                yw8Var.R = false;
                yw8Var.invalidate();
                break;
            case 1:
                wc8 x = ((ujb) obj).x();
                if (x != null) {
                    x.e0(true);
                    break;
                }
                break;
            default:
                bf0 bf0Var = (bf0) obj;
                bf0Var.post(new icb(bf0Var, (byte) 16));
                break;
        }
    }

    @Override // wib
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                yw8 yw8Var = (yw8) obj;
                yw8Var.R = true;
                yw8Var.invalidate();
                break;
            case 1:
                wc8 x = ((ujb) obj).x();
                if (x != null) {
                    x.e0(false);
                }
                dc8 dc8Var = this.f;
                if (dc8Var != null) {
                    dc8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((bf0) obj).setVisibility(0);
                break;
        }
    }
}
