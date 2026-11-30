// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jfb extends lfb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ jfb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // lfb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                wt8 wt8Var = (wt8) obj;
                wt8Var.R = false;
                wt8Var.invalidate();
                break;
            case 1:
                t98 w = ((jgb) obj).w();
                if (w != null) {
                    w.c0(true);
                    break;
                }
                break;
            default:
                de0 de0Var = (de0) obj;
                de0Var.post(new qbb(de0Var, (byte) 8));
                break;
        }
    }

    @Override // lfb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                wt8 wt8Var = (wt8) obj;
                wt8Var.R = true;
                wt8Var.invalidate();
                break;
            case 1:
                t98 w = ((jgb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                z88 z88Var = this.f;
                if (z88Var != null) {
                    z88Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((de0) obj).setVisibility(0);
                break;
        }
    }
}
