// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class hhb extends jhb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ hhb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // jhb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                rv8 rv8Var = (rv8) obj;
                rv8Var.R = false;
                rv8Var.invalidate();
                break;
            case 1:
                ob8 x = ((hib) obj).x();
                if (x != null) {
                    x.e0(true);
                    break;
                }
                break;
            default:
                af0 af0Var = (af0) obj;
                af0Var.post(new ocb(af0Var, (byte) 10));
                break;
        }
    }

    @Override // jhb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                rv8 rv8Var = (rv8) obj;
                rv8Var.R = true;
                rv8Var.invalidate();
                break;
            case 1:
                ob8 x = ((hib) obj).x();
                if (x != null) {
                    x.e0(false);
                }
                ta8 ta8Var = this.f;
                if (ta8Var != null) {
                    ta8Var.setTranslationX(0.0f);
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
