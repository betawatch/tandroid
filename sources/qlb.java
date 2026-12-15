// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class qlb extends slb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ qlb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // slb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                iz8 iz8Var = (iz8) obj;
                iz8Var.R = false;
                iz8Var.invalidate();
                break;
            case 1:
                ff8 w = ((qmb) obj).w();
                if (w != null) {
                    w.W(true);
                    break;
                }
                break;
            default:
                mf0 mf0Var = (mf0) obj;
                mf0Var.post(new y8b((Object) mf0Var, (byte) 23));
                break;
        }
    }

    @Override // slb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                iz8 iz8Var = (iz8) obj;
                iz8Var.R = true;
                iz8Var.invalidate();
                break;
            case 1:
                ff8 w = ((qmb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                le8 le8Var = this.f;
                if (le8Var != null) {
                    le8Var.setTranslationX(0.0f);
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
