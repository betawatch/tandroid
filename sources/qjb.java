// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class qjb extends sjb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ qjb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // sjb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                yy8 yy8Var = (yy8) obj;
                yy8Var.U = false;
                yy8Var.invalidate();
                break;
            case 1:
                bf8 x = ((qkb) obj).x();
                if (x != null) {
                    x.W(true);
                    break;
                }
                break;
            default:
                cg0 cg0Var = (cg0) obj;
                cg0Var.post(new ghb(cg0Var, (byte) 5));
                break;
        }
    }

    @Override // sjb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                yy8 yy8Var = (yy8) obj;
                yy8Var.U = true;
                yy8Var.invalidate();
                break;
            case 1:
                bf8 x = ((qkb) obj).x();
                if (x != null) {
                    x.W(false);
                }
                ie8 ie8Var = this.f;
                if (ie8Var != null) {
                    ie8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((cg0) obj).setVisibility(0);
                break;
        }
    }
}
