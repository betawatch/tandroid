// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lu1 extends u11 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;

    public lu1(ou1 ou1Var, pm1 pm1Var) {
        this.f = ou1Var;
        this.e = pm1Var;
    }

    @Override // u11
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    bm.g3(new hk1(this, (pm1) view, (byte) 22), 250L);
                    break;
                }
                break;
            default:
                if (!z) {
                    bm.g3(new o97((ic6) view, (byte) 20), 240L);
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
                tu1 tu1Var = ((ou1) obj).a;
                pm1 pm1Var = (pm1) view;
                tu1Var.R.uc = pm1Var.getMessageObject().f1();
                kw1 kw1Var = tu1Var.R;
                kw1Var.vc = 4;
                kw1Var.wc = null;
                pm1Var.getMessageObject().r = true;
                pm1Var.invalidate();
                break;
            default:
                ((ic6) view).setLoading((CharacterStyle) obj);
                break;
        }
    }

    public lu1(ic6 ic6Var, CharacterStyle characterStyle) {
        this.e = ic6Var;
        this.f = characterStyle;
    }
}
