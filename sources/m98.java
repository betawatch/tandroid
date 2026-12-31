// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m98 extends LinearLayout implements tue {
    public final aa6 a;
    public final aa6 b;
    public final /* synthetic */ o98 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m98(o98 o98Var, Context context) {
        super(context);
        wue wueVar;
        wue wueVar2;
        this.c = o98Var;
        setOrientation(1);
        int i = ave.X5;
        w98 w98Var = o98Var.t0;
        bwe.h(i, w98Var.getResourceProvider(), this);
        wf0 wf0Var = new wf0(getContext());
        wf0Var.setImageDrawable(new a79(R.raw.utyan_draw, pm.M(120.0f), pm.M(120.0f)));
        addView(wf0Var, g2i.t(ws7.E1, ws7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = ave.s6;
        wueVar = ((e) w98Var).resourceProvider;
        aa6 a = nci.a(context2, 14.0f, i2, false, wueVar);
        this.a = a;
        a.setGravity(17);
        a.setText(rf6.M0(!o98Var.q0 ? 2131749960 : 2131749959, null));
        addView(a, g2i.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = ave.Rc;
        wueVar2 = ((e) w98Var).resourceProvider;
        aa6 a2 = nci.a(context3, 14.0f, i3, false, wueVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(pm.K2(pm.S2(rf6.M0(2131749961, null), -1, 0, new sr7(this, (byte) 23), null), true, pm.M(2.6666667f), pm.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, g2i.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // tue
    public final void updateColors() {
        w98 w98Var = this.c.t0;
        setBackgroundColor(w98Var.getThemedColor(ave.X5));
        this.a.setTextColor(w98Var.getThemedColor(ave.s6));
        int i = ave.Rc;
        int themedColor = w98Var.getThemedColor(i);
        aa6 aa6Var = this.b;
        aa6Var.setTextColor(themedColor);
        aa6Var.setLinkTextColor(w98Var.getThemedColor(i));
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
