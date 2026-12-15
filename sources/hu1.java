// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                    bm.g3(new z97((dd6) view, (byte) 19), 240L);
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
                ((dd6) view).setLoading((CharacterStyle) obj);
                break;
        }
    }

    public hu1(dd6 dd6Var, CharacterStyle characterStyle) {
        this.e = dd6Var;
        this.f = characterStyle;
    }
}
