// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dr8 extends qq8 {
    public static dr8 J2;
    public final n8 H2;
    public final String I2;

    public dr8(e eVar, int i, TLRPC.User user, yz4 yz4Var, String str, boolean z, stb stbVar) {
        super(eVar, i, user, yz4Var, null, stbVar);
        this.I2 = str;
        t31.a((FrameLayout) this.b, new nz((byte) 12));
        if (!z) {
            mc9 mc9Var = this.j1;
            int i2 = this.s0;
            mc9Var.setPadding(i2, 0, i2, ol.M(68.0f));
            n8 n8Var = new n8(getContext(), this.H0);
            this.H2 = n8Var;
            n8Var.setOnClickListener(new ov7(this, (byte) 26));
            n8 n8Var2 = this.H2;
            n8Var2.e = true;
            a61 a61Var = n8Var2.a;
            a61Var.setEnabled(true);
            a61Var.i(pf6.M0(2131749456, null), false, true);
            vub.h(xtb.h5, n8Var2.c, n8Var2.b);
            this.b.addView(this.H2, tye.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        F();
    }

    @Override // ky0
    public final void E() {
        super.E();
        J2 = null;
    }

    @Override // qq8
    public final int V0() {
        return 6;
    }

    @Override // qq8
    public final void W0(View view) {
        ((i96) view).setSlug(this.I2);
    }

    @Override // qq8
    public final View X0(Context context, int i) {
        if (i != 6) {
            return null;
        }
        i96 i96Var = new i96(context, this.H0);
        i96Var.setPadding(0, 0, 0, ol.M(8.0f));
        return i96Var;
    }

    @Override // qq8
    public final void Z0(boolean z) {
        super.Z0(z);
        this.G2.setLineSpacing(ol.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = ol.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = ol.M(12.0f);
        this.G2.setText(ol.H2(ol.O2(pf6.M0(2131749460, "GiftPremiumAboutThisLink"), xtb.Xc, 0, new br8(this, (byte) 0), null), ol.T2(pf6.M0(2131749459, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override // qq8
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
