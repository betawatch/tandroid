// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lc8 extends LinearLayout implements oxb {
    public final dd6 a;
    public final dd6 b;
    public final /* synthetic */ nc8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc8(nc8 nc8Var, Context context) {
        super(context);
        rxb rxbVar;
        rxb rxbVar2;
        this.c = nc8Var;
        setOrientation(1);
        int i = vxb.X5;
        uc8 uc8Var = nc8Var.q0;
        xyb.h(i, uc8Var.getResourceProvider(), this);
        mf0 mf0Var = new mf0(getContext());
        mf0Var.setImageDrawable(new ab9(R.raw.utyan_draw, bm.M(120.0f), bm.M(120.0f)));
        addView(mf0Var, x2f.t(ov7.E1, ov7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = vxb.s6;
        rxbVar = ((e) uc8Var).resourceProvider;
        dd6 a = abf.a(context2, 14.0f, i2, false, rxbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(fi6.M0(!nc8Var.n0 ? 2131750031 : 2131750030, null));
        addView(a, x2f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = vxb.Rc;
        rxbVar2 = ((e) uc8Var).resourceProvider;
        dd6 a2 = abf.a(context3, 14.0f, i3, false, rxbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(bm.I2(bm.Q2(fi6.M0(2131750032, null), -1, 0, new e38(this, (byte) 14), null), true, bm.M(2.6666667f), bm.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, x2f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // oxb
    public final void updateColors() {
        uc8 uc8Var = this.c.q0;
        setBackgroundColor(uc8Var.getThemedColor(vxb.X5));
        this.a.setTextColor(uc8Var.getThemedColor(vxb.s6));
        int i = vxb.Rc;
        int themedColor = uc8Var.getThemedColor(i);
        dd6 dd6Var = this.b;
        dd6Var.setTextColor(themedColor);
        dd6Var.setLinkTextColor(uc8Var.getThemedColor(i));
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
