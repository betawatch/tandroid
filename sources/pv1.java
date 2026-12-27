// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pv1 extends e31 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;

    public pv1(sv1 sv1Var, yn1 yn1Var) {
        this.f = sv1Var;
        this.e = yn1Var;
    }

    @Override // e31
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    an.i3(new wk1(this, (yn1) view, (byte) 22), 250L);
                    break;
                }
                break;
            default:
                if (!z) {
                    an.i3(new o47((nj6) view, (byte) 27), 240L);
                    break;
                }
                break;
        }
    }

    @Override // e31
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        View view = this.e;
        switch (b) {
            case 0:
                yv1 yv1Var = ((sv1) obj).a;
                yn1 yn1Var = (yn1) view;
                yv1Var.U.Gc = yn1Var.getMessageObject().i1();
                qx1 qx1Var = yv1Var.U;
                qx1Var.Hc = 4;
                qx1Var.Ic = null;
                yn1Var.getMessageObject().r = true;
                yn1Var.invalidate();
                break;
            default:
                ((nj6) view).setLoading((CharacterStyle) obj);
                break;
        }
    }

    public pv1(nj6 nj6Var, CharacterStyle characterStyle) {
        this.e = nj6Var;
        this.f = characterStyle;
    }
}
