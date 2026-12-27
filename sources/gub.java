// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gub extends iub {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ gub(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // iub
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                o69 o69Var = (o69) obj;
                o69Var.U = false;
                o69Var.invalidate();
                break;
            case 1:
                fm8 x = ((gvb) obj).x();
                if (x != null) {
                    x.W(true);
                    break;
                }
                break;
            default:
                vg0 vg0Var = (vg0) obj;
                vg0Var.post(new ptb(vg0Var, (byte) 2));
                break;
        }
    }

    @Override // iub
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                o69 o69Var = (o69) obj;
                o69Var.U = true;
                o69Var.invalidate();
                break;
            case 1:
                fm8 x = ((gvb) obj).x();
                if (x != null) {
                    x.W(false);
                }
                ml8 ml8Var = this.f;
                if (ml8Var != null) {
                    ml8Var.setTranslationX(0.0f);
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
