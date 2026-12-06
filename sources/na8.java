// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class na8 extends LinearLayout implements kvb {
    public final db6 a;
    public final db6 b;
    public final /* synthetic */ pa8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na8(pa8 pa8Var, Context context) {
        super(context);
        nvb nvbVar;
        nvb nvbVar2;
        this.c = pa8Var;
        setOrientation(1);
        int i = svb.d6;
        wa8 wa8Var = pa8Var.q0;
        qwb.h(i, wa8Var.getResourceProvider(), this);
        gf0 gf0Var = new gf0(getContext());
        gf0Var.setImageDrawable(new d99(R.raw.utyan_draw, ul.M(120.0f), ul.M(120.0f)));
        addView(gf0Var, n0f.t(yt7.E1, yt7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = svb.y6;
        nvbVar = ((e) wa8Var).resourceProvider;
        db6 a = s8f.a(context2, 14.0f, i2, false, nvbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(fg6.M0(!pa8Var.n0 ? 2131750034 : 2131750033, null));
        addView(a, n0f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = svb.Xc;
        nvbVar2 = ((e) wa8Var).resourceProvider;
        db6 a2 = s8f.a(context3, 14.0f, i3, false, nvbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(ul.H2(ul.P2(fg6.M0(2131750035, null), -1, 0, new k58(this, (byte) 10), null), true, ul.M(2.6666667f), ul.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, n0f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // kvb
    public final void updateColors() {
        wa8 wa8Var = this.c.q0;
        setBackgroundColor(wa8Var.getThemedColor(svb.d6));
        this.a.setTextColor(wa8Var.getThemedColor(svb.y6));
        int i = svb.Xc;
        int themedColor = wa8Var.getThemedColor(i);
        db6 db6Var = this.b;
        db6Var.setTextColor(themedColor);
        db6Var.setLinkTextColor(wa8Var.getThemedColor(i));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
