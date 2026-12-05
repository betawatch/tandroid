// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cu1 extends k11 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;

    public cu1(fu1 fu1Var, em1 em1Var) {
        this.f = fu1Var;
        this.e = em1Var;
    }

    @Override // k11
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    pl.f3(new kk1(this, (em1) view, (byte) 21), 250L);
                    break;
                }
                break;
            default:
                if (!z) {
                    pl.f3(new ob7((ya6) view, (byte) 15), 240L);
                    break;
                }
                break;
        }
    }

    @Override // k11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        View view = this.e;
        switch (b) {
            case 0:
                ku1 ku1Var = ((fu1) obj).a;
                em1 em1Var = (em1) view;
                ku1Var.R.uc = em1Var.getMessageObject().f1();
                bw1 bw1Var = ku1Var.R;
                bw1Var.vc = 4;
                bw1Var.wc = null;
                em1Var.getMessageObject().r = true;
                em1Var.invalidate();
                break;
            default:
                ((ya6) view).setLoading((CharacterStyle) obj);
                break;
        }
    }

    public cu1(ya6 ya6Var, CharacterStyle characterStyle) {
        this.e = ya6Var;
        this.f = characterStyle;
    }
}
