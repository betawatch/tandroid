// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class glb extends ilb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ glb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // ilb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                dz8 dz8Var = (dz8) obj;
                dz8Var.R = false;
                dz8Var.invalidate();
                break;
            case 1:
                bf8 w = ((gmb) obj).w();
                if (w != null) {
                    w.W(true);
                    break;
                }
                break;
            default:
                mf0 mf0Var = (mf0) obj;
                mf0Var.post(new u8b((Object) mf0Var, (byte) 23));
                break;
        }
    }

    @Override // ilb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                dz8 dz8Var = (dz8) obj;
                dz8Var.R = true;
                dz8Var.invalidate();
                break;
            case 1:
                bf8 w = ((gmb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                he8 he8Var = this.f;
                if (he8Var != null) {
                    he8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((mf0) obj).setVisibility(0);
                break;
        }
    }
}
