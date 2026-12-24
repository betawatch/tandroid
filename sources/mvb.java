// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class mvb extends ovb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ mvb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // ovb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                q79 q79Var = (q79) obj;
                q79Var.U = false;
                q79Var.invalidate();
                break;
            case 1:
                jn8 w = ((lwb) obj).w();
                if (w != null) {
                    w.W(true);
                    break;
                }
                break;
            default:
                yg0 yg0Var = (yg0) obj;
                yg0Var.post(new vub(yg0Var, (byte) 2));
                break;
        }
    }

    @Override // ovb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                q79 q79Var = (q79) obj;
                q79Var.U = true;
                q79Var.invalidate();
                break;
            case 1:
                jn8 w = ((lwb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                qm8 qm8Var = this.f;
                if (qm8Var != null) {
                    qm8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((yg0) obj).setVisibility(0);
                break;
        }
    }
}
