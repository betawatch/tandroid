// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class i88 extends LinearLayout implements xsb {
    public final t96 a;
    public final t96 b;
    public final /* synthetic */ k88 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i88(k88 k88Var, Context context) {
        super(context);
        atb atbVar;
        atb atbVar2;
        this.c = k88Var;
        setOrientation(1);
        int i = etb.d6;
        r88 r88Var = k88Var.q0;
        cub.h(i, r88Var.getResourceProvider(), this);
        ne0 ne0Var = new ne0(getContext());
        ne0Var.setImageDrawable(new t69(R.raw.utyan_draw, gl.M(120.0f), gl.M(120.0f)));
        addView(ne0Var, vxe.t(or7.E1, or7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = etb.y6;
        atbVar = ((e) r88Var).resourceProvider;
        t96 a = v5f.a(context2, 14.0f, i2, false, atbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(ue6.M0(!k88Var.n0 ? 2131750033 : 2131750032, null));
        addView(a, vxe.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = etb.Xc;
        atbVar2 = ((e) r88Var).resourceProvider;
        t96 a2 = v5f.a(context3, 14.0f, i3, false, atbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(gl.G2(gl.O2(ue6.M0(2131750034, null), -1, 0, new f58(this, (byte) 6), null), true, gl.M(2.6666667f), gl.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, vxe.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // xsb
    public final void updateColors() {
        r88 r88Var = this.c.q0;
        setBackgroundColor(r88Var.getThemedColor(etb.d6));
        this.a.setTextColor(r88Var.getThemedColor(etb.y6));
        int i = etb.Xc;
        int themedColor = r88Var.getThemedColor(i);
        t96 t96Var = this.b;
        t96Var.setTextColor(themedColor);
        t96Var.setLinkTextColor(r88Var.getThemedColor(i));
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
