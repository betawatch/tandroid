// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class fvb extends hvb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ fvb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // hvb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                n79 n79Var = (n79) obj;
                n79Var.U = false;
                n79Var.invalidate();
                break;
            case 1:
                fn8 x = ((ewb) obj).x();
                if (x != null) {
                    x.W(true);
                    break;
                }
                break;
            default:
                vg0 vg0Var = (vg0) obj;
                vg0Var.post(new oub(vg0Var, (byte) 2));
                break;
        }
    }

    @Override // hvb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                n79 n79Var = (n79) obj;
                n79Var.U = true;
                n79Var.invalidate();
                break;
            case 1:
                fn8 x = ((ewb) obj).x();
                if (x != null) {
                    x.W(false);
                }
                mm8 mm8Var = this.f;
                if (mm8Var != null) {
                    mm8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((vg0) obj).setVisibility(0);
                break;
        }
    }
}
