// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pc8 extends LinearLayout implements xxb {
    public final gd6 a;
    public final gd6 b;
    public final /* synthetic */ rc8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc8(rc8 rc8Var, Context context) {
        super(context);
        ayb aybVar;
        ayb aybVar2;
        this.c = rc8Var;
        setOrientation(1);
        int i = eyb.X5;
        yc8 yc8Var = rc8Var.q0;
        gzb.h(i, yc8Var.getResourceProvider(), this);
        mf0 mf0Var = new mf0(getContext());
        mf0Var.setImageDrawable(new eb9(R.raw.utyan_draw, bm.M(120.0f), bm.M(120.0f)));
        addView(mf0Var, j3f.t(sv7.E1, sv7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = eyb.s6;
        aybVar = ((e) yc8Var).resourceProvider;
        gd6 a = mbf.a(context2, 14.0f, i2, false, aybVar);
        this.a = a;
        a.setGravity(17);
        a.setText(ii6.M0(!rc8Var.n0 ? 2131750031 : 2131750030, null));
        addView(a, j3f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = eyb.Rc;
        aybVar2 = ((e) yc8Var).resourceProvider;
        gd6 a2 = mbf.a(context3, 14.0f, i3, false, aybVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(bm.I2(bm.Q2(ii6.M0(2131750032, null), -1, 0, new j38(this, (byte) 14), null), true, bm.M(2.6666667f), bm.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, j3f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // xxb
    public final void updateColors() {
        yc8 yc8Var = this.c.q0;
        setBackgroundColor(yc8Var.getThemedColor(eyb.X5));
        this.a.setTextColor(yc8Var.getThemedColor(eyb.s6));
        int i = eyb.Rc;
        int themedColor = yc8Var.getThemedColor(i);
        gd6 gd6Var = this.b;
        gd6Var.setTextColor(themedColor);
        gd6Var.setLinkTextColor(yc8Var.getThemedColor(i));
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
