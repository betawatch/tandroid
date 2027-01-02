// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class do8 extends sn8 {
    public static do8 M2;
    public final p8 K2;
    public final String L2;

    public do8(e eVar, int i, w8d w8dVar, cz4 cz4Var, String str, boolean z, ave aveVar) {
        super(eVar, i, w8dVar, cz4Var, null, aveVar);
        this.L2 = str;
        w31.a((FrameLayout) this.b, new j00((byte) 11));
        if (!z) {
            a89 a89Var = this.m1;
            int i2 = this.v0;
            a89Var.setPadding(i2, 0, i2, pm.M(68.0f));
            p8 p8Var = new p8(getContext(), this.K0);
            this.K2 = p8Var;
            p8Var.setOnClickListener(new cl8(this, (byte) 3));
            p8 p8Var2 = this.K2;
            p8Var2.e = true;
            e61 e61Var = p8Var2.a;
            e61Var.setEnabled(true);
            e61Var.i(md6.M0(2131749364, null), false, true);
            fwe.h(eve.b5, p8Var2.c, p8Var2.b);
            this.b.addView(this.K2, f2i.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        D();
    }

    @Override // ny0
    public final void C() {
        super.C();
        M2 = null;
    }

    @Override // sn8
    public final int W0() {
        return 6;
    }

    @Override // sn8
    public final void X0(View view) {
        ((u66) view).setSlug(this.L2);
    }

    @Override // sn8
    public final View Y0(Context context, int i) {
        if (i != 6) {
            return null;
        }
        u66 u66Var = new u66(context, this.K0);
        u66Var.setPadding(0, 0, 0, pm.M(8.0f));
        return u66Var;
    }

    @Override // sn8
    public final void a1(boolean z) {
        super.a1(z);
        this.J2.setLineSpacing(pm.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = pm.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = pm.M(12.0f);
        this.J2.setText(pm.L2(pm.S2(md6.M0(2131749368, "GiftPremiumAboutThisLink"), eve.Rc, 0, new bo8(this, (byte) 0), null), pm.X2(md6.M0(2131749367, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override // sn8
    public final void b1() {
        int i = this.Z1;
        this.a2 = i;
        this.b2 = i + 1;
        int i2 = i + 2;
        this.Z1 = i2;
        this.c2 = i2;
        this.d2 = i2;
        int size = this.R1.size() + i2;
        this.e2 = size;
        this.Z1 = size + 1;
        this.f2 = size;
    }
}
