// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class djb extends fjb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ djb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // fjb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                gx8 gx8Var = (gx8) obj;
                gx8Var.R = false;
                gx8Var.invalidate();
                break;
            case 1:
                dd8 w = ((dkb) obj).w();
                if (w != null) {
                    w.W(true);
                    break;
                }
                break;
            default:
                gf0 gf0Var = (gf0) obj;
                gf0Var.post(new rcb(gf0Var, (byte) 16));
                break;
        }
    }

    @Override // fjb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                gx8 gx8Var = (gx8) obj;
                gx8Var.R = true;
                gx8Var.invalidate();
                break;
            case 1:
                dd8 w = ((dkb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                kc8 kc8Var = this.f;
                if (kc8Var != null) {
                    kc8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((gf0) obj).setVisibility(0);
                break;
        }
    }
}
