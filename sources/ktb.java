// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ktb extends mtb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ktb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // mtb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                d69 d69Var = (d69) obj;
                d69Var.U = false;
                d69Var.invalidate();
                break;
            case 1:
                xl8 x = ((kub) obj).x();
                if (x != null) {
                    x.W(true);
                    break;
                }
                break;
            default:
                xf0 xf0Var = (xf0) obj;
                xf0Var.post(new ibb((Object) xf0Var, (byte) 29));
                break;
        }
    }

    @Override // mtb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                d69 d69Var = (d69) obj;
                d69Var.U = true;
                d69Var.invalidate();
                break;
            case 1:
                xl8 x = ((kub) obj).x();
                if (x != null) {
                    x.W(false);
                }
                el8 el8Var = this.f;
                if (el8Var != null) {
                    el8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((xf0) obj).setVisibility(0);
                break;
        }
    }
}
