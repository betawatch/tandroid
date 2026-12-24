// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class rnb extends tnb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ rnb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // tnb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                z09 z09Var = (z09) obj;
                z09Var.R = false;
                z09Var.invalidate();
                break;
            case 1:
                vg8 x = ((qob) obj).x();
                if (x != null) {
                    x.W(true);
                    break;
                }
                break;
            default:
                mf0 mf0Var = (mf0) obj;
                mf0Var.post(new mcb((Object) mf0Var, (byte) 21));
                break;
        }
    }

    @Override // tnb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                z09 z09Var = (z09) obj;
                z09Var.R = true;
                z09Var.invalidate();
                break;
            case 1:
                vg8 x = ((qob) obj).x();
                if (x != null) {
                    x.W(false);
                }
                cg8 cg8Var = this.f;
                if (cg8Var != null) {
                    cg8Var.setTranslationX(0.0f);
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
