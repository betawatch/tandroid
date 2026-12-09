// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sb8 extends LinearLayout implements fwb {
    public final ic6 a;
    public final ic6 b;
    public final /* synthetic */ ub8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb8(ub8 ub8Var, Context context) {
        super(context);
        iwb iwbVar;
        iwb iwbVar2;
        this.c = ub8Var;
        setOrientation(1);
        int i = nwb.d6;
        bc8 bc8Var = ub8Var.q0;
        lxb.h(i, bc8Var.getResourceProvider(), this);
        lf0 lf0Var = new lf0(getContext());
        lf0Var.setImageDrawable(new ia9(R.raw.utyan_draw, bm.M(120.0f), bm.M(120.0f)));
        addView(lf0Var, k1f.t(dv7.E1, dv7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = nwb.y6;
        iwbVar = ((e) bc8Var).resourceProvider;
        ic6 a = n9f.a(context2, 14.0f, i2, false, iwbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(kh6.M0(!ub8Var.n0 ? 2131750034 : 2131750033, null));
        addView(a, k1f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = nwb.Xc;
        iwbVar2 = ((e) bc8Var).resourceProvider;
        ic6 a2 = n9f.a(context3, 14.0f, i3, false, iwbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(bm.I2(bm.Q2(kh6.M0(2131750035, null), -1, 0, new o28(this, (byte) 14), null), true, bm.M(2.6666667f), bm.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, k1f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // fwb
    public final void updateColors() {
        bc8 bc8Var = this.c.q0;
        setBackgroundColor(bc8Var.getThemedColor(nwb.d6));
        this.a.setTextColor(bc8Var.getThemedColor(nwb.y6));
        int i = nwb.Xc;
        int themedColor = bc8Var.getThemedColor(i);
        ic6 ic6Var = this.b;
        ic6Var.setTextColor(themedColor);
        ic6Var.setLinkTextColor(bc8Var.getThemedColor(i));
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
