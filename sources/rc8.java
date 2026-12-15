// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rc8 extends LinearLayout implements zxb {
    public final id6 a;
    public final id6 b;
    public final /* synthetic */ tc8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc8(tc8 tc8Var, Context context) {
        super(context);
        cyb cybVar;
        cyb cybVar2;
        this.c = tc8Var;
        setOrientation(1);
        int i = gyb.X5;
        ad8 ad8Var = tc8Var.q0;
        izb.h(i, ad8Var.getResourceProvider(), this);
        mf0 mf0Var = new mf0(getContext());
        mf0Var.setImageDrawable(new gb9(R.raw.utyan_draw, bm.M(120.0f), bm.M(120.0f)));
        addView(mf0Var, l3f.t(uv7.E1, uv7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = gyb.s6;
        cybVar = ((e) ad8Var).resourceProvider;
        id6 a = obf.a(context2, 14.0f, i2, false, cybVar);
        this.a = a;
        a.setGravity(17);
        a.setText(ki6.M0(!tc8Var.n0 ? 2131750031 : 2131750030, null));
        addView(a, l3f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = gyb.Rc;
        cybVar2 = ((e) ad8Var).resourceProvider;
        id6 a2 = obf.a(context3, 14.0f, i3, false, cybVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(bm.I2(bm.Q2(ki6.M0(2131750032, null), -1, 0, new j28(this, (byte) 15), null), true, bm.M(2.6666667f), bm.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, l3f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // zxb
    public final void updateColors() {
        ad8 ad8Var = this.c.q0;
        setBackgroundColor(ad8Var.getThemedColor(gyb.X5));
        this.a.setTextColor(ad8Var.getThemedColor(gyb.s6));
        int i = gyb.Rc;
        int themedColor = ad8Var.getThemedColor(i);
        id6 id6Var = this.b;
        id6Var.setTextColor(themedColor);
        id6Var.setLinkTextColor(ad8Var.getThemedColor(i));
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
