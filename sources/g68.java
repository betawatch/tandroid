// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g68 extends LinearLayout implements tqb {
    public final n86 a;
    public final n86 b;
    public final /* synthetic */ i68 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g68(i68 i68Var, Context context) {
        super(context);
        wqb wqbVar;
        wqb wqbVar2;
        this.c = i68Var;
        setOrientation(1);
        int i = brb.d6;
        p68 p68Var = i68Var.q0;
        asb.h(i, p68Var.getResourceProvider(), this);
        df0 df0Var = new df0(getContext());
        df0Var.setImageDrawable(new q49(R.raw.utyan_draw, hm.L(120.0f), hm.L(120.0f)));
        addView(df0Var, dve.t(op7.E1, op7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = brb.y6;
        wqbVar = ((e) p68Var).resourceProvider;
        n86 a = k3f.a(context2, 14.0f, i2, false, wqbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(nd6.M0(!i68Var.n0 ? 2131750009 : 2131750008, null));
        addView(a, dve.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = brb.Xc;
        wqbVar2 = ((e) p68Var).resourceProvider;
        n86 a2 = k3f.a(context3, 14.0f, i3, false, wqbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(hm.F2(hm.N2(nd6.M0(2131750010, null), -1, 0, new z48(this, (byte) 3), null), true, hm.L(2.6666667f), hm.L(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, dve.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // tqb
    public final void updateColors() {
        p68 p68Var = this.c.q0;
        setBackgroundColor(p68Var.getThemedColor(brb.d6));
        this.a.setTextColor(p68Var.getThemedColor(brb.y6));
        int i = brb.Xc;
        int themedColor = p68Var.getThemedColor(i);
        n86 n86Var = this.b;
        n86Var.setTextColor(themedColor);
        n86Var.setLinkTextColor(p68Var.getThemedColor(i));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
