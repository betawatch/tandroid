// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class slb extends ulb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ slb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // ulb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                kz8 kz8Var = (kz8) obj;
                kz8Var.R = false;
                kz8Var.invalidate();
                break;
            case 1:
                hf8 w = ((smb) obj).w();
                if (w != null) {
                    w.W(true);
                    break;
                }
                break;
            default:
                mf0 mf0Var = (mf0) obj;
                mf0Var.post(new g8b((Object) mf0Var, (byte) 24));
                break;
        }
    }

    @Override // ulb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                kz8 kz8Var = (kz8) obj;
                kz8Var.R = true;
                kz8Var.invalidate();
                break;
            case 1:
                hf8 w = ((smb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                ne8 ne8Var = this.f;
                if (ne8Var != null) {
                    ne8Var.setTranslationX(0.0f);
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
