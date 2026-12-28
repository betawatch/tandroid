// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kr1 extends d21 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ od2 f;
    public final /* synthetic */ yv1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ kr1(yv1 yv1Var, int i, Object obj, od2 od2Var, byte b) {
        this.d = b;
        this.g = yv1Var;
        this.e = i;
        this.h = obj;
        this.f = od2Var;
    }

    @Override // d21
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

    @Override // d21
    public final void d() {
        byte b = this.d;
        od2 od2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        yv1 yv1Var = this.g;
        switch (b) {
            case 0:
                yv1Var.Gc = i;
                yv1Var.Hc = 1;
                yv1Var.Ic = (CharacterStyle) obj;
                od2Var.invalidate();
                break;
            default:
                yv1Var.Gc = i;
                yv1Var.Hc = 3;
                yv1Var.Jc = (String) obj;
                od2Var.invalidate();
                break;
        }
    }
}
