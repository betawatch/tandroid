// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ga8 extends LinearLayout implements evb {
    public final ya6 a;
    public final ya6 b;
    public final /* synthetic */ ia8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga8(ia8 ia8Var, Context context) {
        super(context);
        hvb hvbVar;
        hvb hvbVar2;
        this.c = ia8Var;
        setOrientation(1);
        int i = lvb.d6;
        pa8 pa8Var = ia8Var.q0;
        jwb.h(i, pa8Var.getResourceProvider(), this);
        bf0 bf0Var = new bf0(getContext());
        bf0Var.setImageDrawable(new u89(R.raw.utyan_draw, pl.M(120.0f), pl.M(120.0f)));
        addView(bf0Var, j0f.t(rt7.E1, rt7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = lvb.y6;
        hvbVar = ((e) pa8Var).resourceProvider;
        ya6 a = n8f.a(context2, 14.0f, i2, false, hvbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(ag6.M0(!ia8Var.n0 ? 2131750033 : 2131750032, null));
        addView(a, j0f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = lvb.Xc;
        hvbVar2 = ((e) pa8Var).resourceProvider;
        ya6 a2 = n8f.a(context3, 14.0f, i3, false, hvbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(pl.H2(pl.P2(ag6.M0(2131750034, null), -1, 0, new s58(this, (byte) 9), null), true, pl.M(2.6666667f), pl.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, j0f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // evb
    public final void updateColors() {
        pa8 pa8Var = this.c.q0;
        setBackgroundColor(pa8Var.getThemedColor(lvb.d6));
        this.a.setTextColor(pa8Var.getThemedColor(lvb.y6));
        int i = lvb.Xc;
        int themedColor = pa8Var.getThemedColor(i);
        ya6 ya6Var = this.b;
        ya6Var.setTextColor(themedColor);
        ya6Var.setLinkTextColor(pa8Var.getThemedColor(i));
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
