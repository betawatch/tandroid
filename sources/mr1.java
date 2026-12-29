// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mr1 extends e21 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ pd2 f;
    public final /* synthetic */ yv1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ mr1(yv1 yv1Var, int i, Object obj, pd2 pd2Var, byte b) {
        this.d = b;
        this.g = yv1Var;
        this.e = i;
        this.h = obj;
        this.f = pd2Var;
    }

    @Override // e21
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    nm.i3(new xe((Object) this, this.e, (byte) 15), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    nm.i3(new xe((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
        }
    }

    @Override // e21
    public final void d() {
        byte b = this.d;
        pd2 pd2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        yv1 yv1Var = this.g;
        switch (b) {
            case 0:
                yv1Var.Gc = i;
                yv1Var.Hc = 1;
                yv1Var.Ic = (CharacterStyle) obj;
                pd2Var.invalidate();
                break;
            default:
                yv1Var.Gc = i;
                yv1Var.Hc = 3;
                yv1Var.Jc = (String) obj;
                pd2Var.invalidate();
                break;
        }
    }
}
