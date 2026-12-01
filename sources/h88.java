// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h88 extends LinearLayout implements vsb {
    public final t96 a;
    public final t96 b;
    public final /* synthetic */ j88 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h88(j88 j88Var, Context context) {
        super(context);
        ysb ysbVar;
        ysb ysbVar2;
        this.c = j88Var;
        setOrientation(1);
        int i = ctb.d6;
        q88 q88Var = j88Var.q0;
        aub.h(i, q88Var.getResourceProvider(), this);
        ne0 ne0Var = new ne0(getContext());
        ne0Var.setImageDrawable(new r69(R.raw.utyan_draw, gl.M(120.0f), gl.M(120.0f)));
        addView(ne0Var, uxe.t(nr7.E1, nr7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = ctb.y6;
        ysbVar = ((e) q88Var).resourceProvider;
        t96 a = u5f.a(context2, 14.0f, i2, false, ysbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(ve6.M0(!j88Var.n0 ? 2131750033 : 2131750032, null));
        addView(a, uxe.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = ctb.Xc;
        ysbVar2 = ((e) q88Var).resourceProvider;
        t96 a2 = u5f.a(context3, 14.0f, i3, false, ysbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(gl.G2(gl.O2(ve6.M0(2131750034, null), -1, 0, new a78(this, (byte) 3), null), true, gl.M(2.6666667f), gl.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, uxe.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // vsb
    public final void updateColors() {
        q88 q88Var = this.c.q0;
        setBackgroundColor(q88Var.getThemedColor(ctb.d6));
        this.a.setTextColor(q88Var.getThemedColor(ctb.y6));
        int i = ctb.Xc;
        int themedColor = q88Var.getThemedColor(i);
        t96 t96Var = this.b;
        t96Var.setTextColor(themedColor);
        t96Var.setLinkTextColor(q88Var.getThemedColor(i));
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
