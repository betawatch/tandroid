// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hu1 extends p11 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;

    public hu1(ku1 ku1Var, km1 km1Var) {
        this.f = ku1Var;
        this.e = km1Var;
    }

    @Override // p11
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    ul.f3(new qk1(this, (km1) view, (byte) 21), 250L);
                    break;
                }
                break;
            default:
                if (!z) {
                    ul.f3(new ub7((db6) view, (byte) 16), 240L);
                    break;
                }
                break;
        }
    }

    @Override // p11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        View view = this.e;
        switch (b) {
            case 0:
                pu1 pu1Var = ((ku1) obj).a;
                km1 km1Var = (km1) view;
                pu1Var.R.uc = km1Var.getMessageObject().f1();
                gw1 gw1Var = pu1Var.R;
                gw1Var.vc = 4;
                gw1Var.wc = null;
                km1Var.getMessageObject().r = true;
                km1Var.invalidate();
                break;
            default:
                ((db6) view).setLoading((CharacterStyle) obj);
                break;
        }
    }

    public hu1(db6 db6Var, CharacterStyle characterStyle) {
        this.e = db6Var;
        this.f = characterStyle;
    }
}
