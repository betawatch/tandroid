// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ul3 extends iw9 {
    public boolean W;
    public zm3 a0;
    public final /* synthetic */ tm3 b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ an3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul3(an3 an3Var, Context context, tm3 tm3Var, Context context2) {
        super(context);
        this.d0 = an3Var;
        this.b0 = tm3Var;
        this.c0 = context2;
        this.e = 0.0f;
        this.n = new cp((int[]) null);
        this.Q = true;
    }

    @Override // iw9
    public final void d(boolean z) {
        zm3 zm3Var = this.a0;
        zm3Var.c.G = true;
        zm3Var.d.N(this.a0.a, c());
        zm3 zm3Var2 = this.a0;
        zm3Var2.d.K = false;
        zm3Var2.K.K = false;
        an3 an3Var = this.d0;
        an3Var.c5(false, true);
        this.a0.a.setClipChildren(true);
        this.a0.a.invalidate();
        this.a0.d.f();
        this.a0.K.f();
        this.a0.a.K1(null, 0.0f, z);
        an3Var.H = false;
        this.b0.requestLayout();
        if (!c()) {
            an3Var.U = true;
            if (an3Var.R != 0.0f) {
                an3Var.V = true;
            }
            View view = an3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        im3 im3Var = an3Var.G0;
        if (im3Var != null) {
            im3Var.S();
        }
        an3Var.A5(false, true);
        an3Var.g3();
        an3Var.y5();
    }

    @Override // iw9
    public final void e(boolean z) {
        d65 d65Var;
        int i;
        an3 an3Var = this.d0;
        an3Var.H = true;
        an3Var.I = z;
        this.b0.requestLayout();
        zm3 zm3Var = an3Var.i0[0];
        this.a0 = zm3Var;
        if (zm3Var.J == null) {
            zm3Var.J = new sl3(this.c0, null);
            d65Var = ((e) an3Var).glassEngine;
            d65Var.b(this.a0.J);
            this.a0.J.setLayoutManager(new tl3(this, this.a0));
            zm3 zm3Var2 = this.a0;
            int i2 = this.a0.s;
            int i3 = an3Var.b3;
            boolean z2 = an3Var.q2;
            ArrayList arrayList = an3Var.N2;
            i = ((e) an3Var).currentAccount;
            zm3Var2.K = new ln3(an3Var, this.c0, i2, i3, z2, arrayList, i, an3Var.K);
            zm3 zm3Var3 = this.a0;
            ln3 ln3Var = zm3Var3.K;
            ln3Var.W = true;
            zm3Var3.J.setAdapter(ln3Var);
            zm3 zm3Var4 = this.a0;
            zm3Var4.addView(zm3Var4.J);
        }
        if (!z) {
            an3Var.U = false;
            ci9 O = this.a0.a.O((an3Var.F3() && this.a0.s == 0) ? 1 : 0, false);
            an3Var.e5((O == null || O.a.getTop() < this.a0.a.getPaddingTop()) ? -an3Var.x3() : 0.0f);
        }
        this.a0.a.I0();
        zm3 zm3Var5 = this.a0;
        ln3 ln3Var2 = zm3Var5.K;
        ln3Var2.h = zm3Var5.s;
        ln3Var2.f();
        zm3 zm3Var6 = this.a0;
        zm3Var6.d.N(zm3Var6.a, false);
        zm3 zm3Var7 = this.a0;
        zm3Var7.d.K = true;
        zm3Var7.K.K = true;
        zm3Var7.c.H = false;
        an3Var.c5(true, true);
        an3Var.I3(this.W);
        this.a0.d.f();
        this.a0.K.f();
        float f = an3Var.R;
        if (z) {
            f = -f;
        }
        zm3 zm3Var8 = this.a0;
        zm3Var8.a.K1(zm3Var8.J, f, false);
        this.a0.a.setClipChildren(false);
        this.a0.a.I0();
        an3Var.g3();
        an3Var.y5();
    }

    @Override // iw9
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        an3 an3Var = this.d0;
        aVar = ((e) an3Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) an3Var).actionBar;
        return aVar2.getOccupyStatusBar();
    }

    @Override // iw9
    public final void setOpenProgress(float f) {
        a aVar;
        a aVar2;
        wm3 wm3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        boolean z = f > 0.0f;
        if (this.W != z) {
            this.W = z;
        }
        an3 an3Var = this.d0;
        View view = an3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) an3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) an3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) an3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) an3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) an3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) an3Var).actionBar;
            aVar3.getBackButton().setAlpha(f != 1.0f ? 1.0f : 0.0f);
        }
        if (an3Var.b3 != 0 || an3Var.d3 != 0) {
            Paint paint = an3Var.k1;
            int i = yle.X5;
            paint.setColor(so2.f(f, an3Var.getThemedColor(i), an3Var.getThemedColor(i)));
        }
        zm3 zm3Var = this.a0;
        if (zm3Var != null) {
            zm3Var.a.setOpenRightFragmentProgress(f);
        }
        an3Var.f3();
        an3Var.k3();
        an3Var.X2();
        an3Var.h3();
        zm3 zm3Var2 = an3Var.i0[0];
        if (zm3Var2 != null && (wm3Var = zm3Var2.a) != null) {
            wm3Var.requestLayout();
        }
        View view2 = an3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
