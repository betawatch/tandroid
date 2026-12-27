// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oj8 extends LinearLayout implements ypd {
    public final nj6 a;
    public final nj6 b;
    public final /* synthetic */ qj8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj8(qj8 qj8Var, Context context) {
        super(context);
        bqd bqdVar;
        bqd bqdVar2;
        this.c = qj8Var;
        setOrientation(1);
        int i = fqd.X5;
        xj8 xj8Var = qj8Var.t0;
        hrd.h(i, xj8Var.getResourceProvider(), this);
        vg0 vg0Var = new vg0(getContext());
        vg0Var.setImageDrawable(new qi9(R.raw.utyan_draw, an.M(120.0f), an.M(120.0f)));
        addView(vg0Var, hyg.t(q28.E1, q28.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = fqd.s6;
        bqdVar = ((e) xj8Var).resourceProvider;
        nj6 a = q7h.a(context2, 14.0f, i2, false, bqdVar);
        this.a = a;
        a.setGravity(17);
        a.setText(oo6.M0(!qj8Var.q0 ? 2131749960 : 2131749959, null));
        addView(a, hyg.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = fqd.Rc;
        bqdVar2 = ((e) xj8Var).resourceProvider;
        nj6 a2 = q7h.a(context3, 14.0f, i3, false, bqdVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(an.K2(an.S2(oo6.M0(2131749961, null), -1, 0, new e28(this, (byte) 22), null), true, an.M(2.6666667f), an.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, hyg.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // ypd
    public final void updateColors() {
        xj8 xj8Var = this.c.t0;
        setBackgroundColor(xj8Var.getThemedColor(fqd.X5));
        this.a.setTextColor(xj8Var.getThemedColor(fqd.s6));
        int i = fqd.Rc;
        int themedColor = xj8Var.getThemedColor(i);
        nj6 nj6Var = this.b;
        nj6Var.setTextColor(themedColor);
        nj6Var.setLinkTextColor(xj8Var.getThemedColor(i));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
