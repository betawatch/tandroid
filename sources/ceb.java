// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ceb extends eeb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ceb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // eeb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                ns8 ns8Var = (ns8) obj;
                ns8Var.R = false;
                ns8Var.invalidate();
                break;
            case 1:
                m88 w = ((cfb) obj).w();
                if (w != null) {
                    w.c0(true);
                    break;
                }
                break;
            default:
                de0 de0Var = (de0) obj;
                de0Var.post(new ibb(de0Var, (byte) 7));
                break;
        }
    }

    @Override // eeb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                ns8 ns8Var = (ns8) obj;
                ns8Var.R = true;
                ns8Var.invalidate();
                break;
            case 1:
                m88 w = ((cfb) obj).w();
                if (w != null) {
                    w.c0(false);
                }
                s78 s78Var = this.f;
                if (s78Var != null) {
                    s78Var.setTranslationX(0.0f);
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
