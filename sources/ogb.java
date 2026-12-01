// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class ogb extends qgb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ogb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // qgb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                bv8 bv8Var = (bv8) obj;
                bv8Var.R = false;
                bv8Var.invalidate();
                break;
            case 1:
                ya8 w = ((ohb) obj).w();
                if (w != null) {
                    w.c0(true);
                    break;
                }
                break;
            default:
                ne0 ne0Var = (ne0) obj;
                ne0Var.post(new pbb(ne0Var, (byte) 12));
                break;
        }
    }

    @Override // qgb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                bv8 bv8Var = (bv8) obj;
                bv8Var.R = true;
                bv8Var.invalidate();
                break;
            case 1:
                ya8 w = ((ohb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                da8 da8Var = this.f;
                if (da8Var != null) {
                    da8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((ne0) obj).setVisibility(0);
                break;
        }
    }
}
