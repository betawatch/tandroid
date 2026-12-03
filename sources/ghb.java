// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ghb extends ihb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ghb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // ihb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                qv8 qv8Var = (qv8) obj;
                qv8Var.R = false;
                qv8Var.invalidate();
                break;
            case 1:
                nb8 x = ((gib) obj).x();
                if (x != null) {
                    x.e0(true);
                    break;
                }
                break;
            default:
                af0 af0Var = (af0) obj;
                af0Var.post(new ncb(af0Var, (byte) 10));
                break;
        }
    }

    @Override // ihb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                qv8 qv8Var = (qv8) obj;
                qv8Var.R = true;
                qv8Var.invalidate();
                break;
            case 1:
                nb8 x = ((gib) obj).x();
                if (x != null) {
                    x.e0(false);
                }
                sa8 sa8Var = this.f;
                if (sa8Var != null) {
                    sa8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((af0) obj).setVisibility(0);
                break;
        }
    }
}
