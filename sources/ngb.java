// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ngb extends pgb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ngb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // pgb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                av8 av8Var = (av8) obj;
                av8Var.R = false;
                av8Var.invalidate();
                break;
            case 1:
                xa8 w = ((nhb) obj).w();
                if (w != null) {
                    w.c0(true);
                    break;
                }
                break;
            default:
                ne0 ne0Var = (ne0) obj;
                ne0Var.post(new ubb(ne0Var, (byte) 10));
                break;
        }
    }

    @Override // pgb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                av8 av8Var = (av8) obj;
                av8Var.R = true;
                av8Var.invalidate();
                break;
            case 1:
                xa8 w = ((nhb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                ca8 ca8Var = this.f;
                if (ca8Var != null) {
                    ca8Var.setTranslationX(0.0f);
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
