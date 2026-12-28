// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kc8 extends LinearLayout implements tie {
    public final kd6 a;
    public final kd6 b;
    public final /* synthetic */ mc8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc8(mc8 mc8Var, Context context) {
        super(context);
        wie wieVar;
        wie wieVar2;
        this.c = mc8Var;
        setOrientation(1);
        int i = aje.X5;
        uc8 uc8Var = mc8Var.t0;
        cke.h(i, uc8Var.getResourceProvider(), this);
        cg0 cg0Var = new cg0(getContext());
        cg0Var.setImageDrawable(new pa9(R.raw.utyan_draw, nm.M(120.0f), nm.M(120.0f)));
        addView(cg0Var, nqh.t(yv7.E1, yv7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = aje.s6;
        wieVar = ((e) uc8Var).resourceProvider;
        kd6 a = c0i.a(context2, 14.0f, i2, false, wieVar);
        this.a = a;
        a.setGravity(17);
        a.setText(ki6.M0(!mc8Var.q0 ? 2131749960 : 2131749959, null));
        addView(a, nqh.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = aje.Rc;
        wieVar2 = ((e) uc8Var).resourceProvider;
        kd6 a2 = c0i.a(context3, 14.0f, i3, false, wieVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(nm.K2(nm.S2(ki6.M0(2131749961, null), -1, 0, new su7(this, (byte) 24), null), true, nm.M(2.6666667f), nm.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, nqh.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // tie
    public final void updateColors() {
        uc8 uc8Var = this.c.t0;
        setBackgroundColor(uc8Var.getThemedColor(aje.X5));
        this.a.setTextColor(uc8Var.getThemedColor(aje.s6));
        int i = aje.Rc;
        int themedColor = uc8Var.getThemedColor(i);
        kd6 kd6Var = this.b;
        kd6Var.setTextColor(themedColor);
        kd6Var.setLinkTextColor(uc8Var.getThemedColor(i));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
