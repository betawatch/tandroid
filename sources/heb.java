// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class heb extends jeb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ heb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // jeb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                ov8 ov8Var = (ov8) obj;
                ov8Var.U = false;
                ov8Var.invalidate();
                break;
            case 1:
                xb8 x = ((efb) obj).x();
                if (x != null) {
                    x.W(true);
                    break;
                }
                break;
            default:
                wf0 wf0Var = (wf0) obj;
                wf0Var.post(new ocb(wf0Var, (byte) 4));
                break;
        }
    }

    @Override // jeb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                ov8 ov8Var = (ov8) obj;
                ov8Var.U = true;
                ov8Var.invalidate();
                break;
            case 1:
                xb8 x = ((efb) obj).x();
                if (x != null) {
                    x.W(false);
                }
                eb8 eb8Var = this.f;
                if (eb8Var != null) {
                    eb8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((wf0) obj).setVisibility(0);
                break;
        }
    }
}
