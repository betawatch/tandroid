// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jb8 extends LinearLayout implements bwb {
    public final hc6 a;
    public final hc6 b;
    public final /* synthetic */ lb8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb8(lb8 lb8Var, Context context) {
        super(context);
        ewb ewbVar;
        ewb ewbVar2;
        this.c = lb8Var;
        setOrientation(1);
        int i = jwb.d6;
        sb8 sb8Var = lb8Var.q0;
        hxb.h(i, sb8Var.getResourceProvider(), this);
        lf0 lf0Var = new lf0(getContext());
        lf0Var.setImageDrawable(new z99(R.raw.utyan_draw, am.M(120.0f), am.M(120.0f)));
        addView(lf0Var, b1f.t(ru7.E1, ru7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = jwb.y6;
        ewbVar = ((e) sb8Var).resourceProvider;
        hc6 a = e9f.a(context2, 14.0f, i2, false, ewbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(jh6.M0(!lb8Var.n0 ? 2131750035 : 2131750034, null));
        addView(a, b1f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = jwb.Xc;
        ewbVar2 = ((e) sb8Var).resourceProvider;
        hc6 a2 = e9f.a(context3, 14.0f, i3, false, ewbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(am.I2(am.Q2(jh6.M0(2131750036, null), -1, 0, new w48(this, (byte) 12), null), true, am.M(2.6666667f), am.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, b1f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // bwb
    public final void updateColors() {
        sb8 sb8Var = this.c.q0;
        setBackgroundColor(sb8Var.getThemedColor(jwb.d6));
        this.a.setTextColor(sb8Var.getThemedColor(jwb.y6));
        int i = jwb.Xc;
        int themedColor = sb8Var.getThemedColor(i);
        hc6 hc6Var = this.b;
        hc6Var.setTextColor(themedColor);
        hc6Var.setLinkTextColor(sb8Var.getThemedColor(i));
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
