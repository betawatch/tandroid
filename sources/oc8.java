// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class oc8 extends LinearLayout implements vxb {
    public final fd6 a;
    public final fd6 b;
    public final /* synthetic */ qc8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc8(qc8 qc8Var, Context context) {
        super(context);
        yxb yxbVar;
        yxb yxbVar2;
        this.c = qc8Var;
        setOrientation(1);
        int i = cyb.X5;
        xc8 xc8Var = qc8Var.q0;
        ezb.h(i, xc8Var.getResourceProvider(), this);
        mf0 mf0Var = new mf0(getContext());
        mf0Var.setImageDrawable(new db9(R.raw.utyan_draw, bm.M(120.0f), bm.M(120.0f)));
        addView(mf0Var, h3f.t(rv7.E1, rv7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = cyb.s6;
        yxbVar = ((e) xc8Var).resourceProvider;
        fd6 a = kbf.a(context2, 14.0f, i2, false, yxbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(hi6.M0(!qc8Var.n0 ? 2131750031 : 2131750030, null));
        addView(a, h3f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = cyb.Rc;
        yxbVar2 = ((e) xc8Var).resourceProvider;
        fd6 a2 = kbf.a(context3, 14.0f, i3, false, yxbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(bm.I2(bm.Q2(hi6.M0(2131750032, null), -1, 0, new i38(this, (byte) 14), null), true, bm.M(2.6666667f), bm.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, h3f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // vxb
    public final void updateColors() {
        xc8 xc8Var = this.c.q0;
        setBackgroundColor(xc8Var.getThemedColor(cyb.X5));
        this.a.setTextColor(xc8Var.getThemedColor(cyb.s6));
        int i = cyb.Rc;
        int themedColor = xc8Var.getThemedColor(i);
        fd6 fd6Var = this.b;
        fd6Var.setTextColor(themedColor);
        fd6Var.setLinkTextColor(xc8Var.getThemedColor(i));
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
