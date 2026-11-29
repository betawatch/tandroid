// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class leb extends neb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ leb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // neb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                xs8 xs8Var = (xs8) obj;
                xs8Var.R = false;
                xs8Var.invalidate();
                break;
            case 1:
                x88 w = ((lfb) obj).w();
                if (w != null) {
                    w.c0(true);
                    break;
                }
                break;
            default:
                df0 df0Var = (df0) obj;
                df0Var.post(new bab(df0Var, (byte) 9));
                break;
        }
    }

    @Override // neb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                xs8 xs8Var = (xs8) obj;
                xs8Var.R = true;
                xs8Var.invalidate();
                break;
            case 1:
                x88 w = ((lfb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                c88 c88Var = this.f;
                if (c88Var != null) {
                    c88Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((df0) obj).setVisibility(0);
                break;
        }
    }
}
