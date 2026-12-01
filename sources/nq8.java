// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nq8 extends aq8 {
    public static nq8 J2;
    public final n8 H2;
    public final String I2;

    public nq8(e eVar, int i, TLRPC.User user, ez4 ez4Var, String str, boolean z, ysb ysbVar) {
        super(eVar, i, user, ez4Var, null, ysbVar);
        this.I2 = str;
        h31.a((FrameLayout) this.b, new az((byte) 12));
        if (!z) {
            tb9 tb9Var = this.j1;
            int i2 = this.s0;
            tb9Var.setPadding(i2, 0, i2, gl.M(68.0f));
            n8 n8Var = new n8(getContext(), this.H0);
            this.H2 = n8Var;
            n8Var.setOnClickListener(new xu7(this, (byte) 26));
            n8 n8Var2 = this.H2;
            n8Var2.e = true;
            o51 o51Var = n8Var2.a;
            o51Var.setEnabled(true);
            o51Var.i(ve6.M0(2131749456, null), false, true);
            aub.h(ctb.h5, n8Var2.c, n8Var2.b);
            this.b.addView(this.H2, uxe.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        G();
    }

    @Override // yx0
    public final void F() {
        super.F();
        J2 = null;
    }

    @Override // aq8
    public final int V0() {
        return 6;
    }

    @Override // aq8
    public final void W0(View view) {
        ((o86) view).setSlug(this.I2);
    }

    @Override // aq8
    public final View X0(Context context, int i) {
        if (i != 6) {
            return null;
        }
        o86 o86Var = new o86(context, this.H0);
        o86Var.setPadding(0, 0, 0, gl.M(8.0f));
        return o86Var;
    }

    @Override // aq8
    public final void Z0(boolean z) {
        super.Z0(z);
        this.G2.setLineSpacing(gl.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = gl.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = gl.M(12.0f);
        this.G2.setText(gl.H2(gl.O2(ve6.M0(2131749460, "GiftPremiumAboutThisLink"), ctb.Xc, 0, new lq8(this, (byte) 0), null), gl.T2(ve6.M0(2131749459, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override // aq8
    public final void a1() {
        int i = this.W1;
        this.X1 = i;
        this.Y1 = i + 1;
        int i2 = i + 2;
        this.W1 = i2;
        this.Z1 = i2;
        this.a2 = i2;
        int size = this.O1.size() + i2;
        this.b2 = size;
        this.W1 = size + 1;
        this.c2 = size;
    }
}
