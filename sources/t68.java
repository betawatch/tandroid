// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t68 extends LinearLayout implements xue {
    public final x76 a;
    public final x76 b;
    public final /* synthetic */ v68 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t68(v68 v68Var, Context context) {
        super(context);
        ave aveVar;
        ave aveVar2;
        this.c = v68Var;
        setOrientation(1);
        int i = eve.X5;
        d78 d78Var = v68Var.t0;
        fwe.h(i, d78Var.getResourceProvider(), this);
        vf0 vf0Var = new vf0(getContext());
        vf0Var.setImageDrawable(new n39(R.raw.utyan_draw, pm.M(120.0f), pm.M(120.0f)));
        addView(vf0Var, f2i.t(jq7.E1, jq7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = eve.s6;
        aveVar = ((e) d78Var).resourceProvider;
        x76 a = wdi.a(context2, 14.0f, i2, false, aveVar);
        this.a = a;
        a.setGravity(17);
        a.setText(md6.M0(!v68Var.q0 ? 2131749960 : 2131749959, null));
        addView(a, f2i.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = eve.Rc;
        aveVar2 = ((e) d78Var).resourceProvider;
        x76 a2 = wdi.a(context3, 14.0f, i3, false, aveVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(pm.K2(pm.S2(md6.M0(2131749961, null), -1, 0, new xp7(this, (byte) 22), null), true, pm.M(2.6666667f), pm.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, f2i.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // xue
    public final void updateColors() {
        d78 d78Var = this.c.t0;
        setBackgroundColor(d78Var.getThemedColor(eve.X5));
        this.a.setTextColor(d78Var.getThemedColor(eve.s6));
        int i = eve.Rc;
        int themedColor = d78Var.getThemedColor(i);
        x76 x76Var = this.b;
        x76Var.setTextColor(themedColor);
        x76Var.setLinkTextColor(d78Var.getThemedColor(i));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
