// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hu1 extends u11 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;

    public hu1(ku1 ku1Var, lm1 lm1Var) {
        this.f = ku1Var;
        this.e = lm1Var;
    }

    @Override // u11
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    bm.g3(new hk1(this, (lm1) view, (byte) 20), 250L);
                    break;
                }
                break;
            default:
                if (!z) {
                    bm.g3(new da7((gd6) view, (byte) 19), 240L);
                    break;
                }
                break;
        }
    }

    @Override // u11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        View view = this.e;
        switch (b) {
            case 0:
                pu1 pu1Var = ((ku1) obj).a;
                lm1 lm1Var = (lm1) view;
                pu1Var.R.xc = lm1Var.getMessageObject().f1();
                gw1 gw1Var = pu1Var.R;
                gw1Var.yc = 4;
                gw1Var.zc = null;
                lm1Var.getMessageObject().r = true;
                lm1Var.invalidate();
                break;
            default:
                ((gd6) view).setLoading((CharacterStyle) obj);
                break;
        }
    }

    public hu1(gd6 gd6Var, CharacterStyle characterStyle) {
        this.e = gd6Var;
        this.f = characterStyle;
    }
}
