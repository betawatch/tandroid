// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ujb extends wjb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ujb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // wjb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                dy8 dy8Var = (dy8) obj;
                dy8Var.R = false;
                dy8Var.invalidate();
                break;
            case 1:
                zd8 w = ((ukb) obj).w();
                if (w != null) {
                    w.W(true);
                    break;
                }
                break;
            default:
                lf0 lf0Var = (lf0) obj;
                lf0Var.post(new lab((Object) lf0Var, (byte) 20));
                break;
        }
    }

    @Override // wjb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                dy8 dy8Var = (dy8) obj;
                dy8Var.R = true;
                dy8Var.invalidate();
                break;
            case 1:
                zd8 w = ((ukb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                fd8 fd8Var = this.f;
                if (fd8Var != null) {
                    fd8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((lf0) obj).setVisibility(0);
                break;
        }
    }
}
