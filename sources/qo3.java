// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qo3 extends x2a {
    public boolean W;
    public xp3 a0;
    public final /* synthetic */ rp3 b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ yp3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo3(yp3 yp3Var, Context context, rp3 rp3Var, Context context2) {
        super(context);
        this.d0 = yp3Var;
        this.b0 = rp3Var;
        this.c0 = context2;
        this.e = 0.0f;
        this.n = new pp((int[]) null);
        this.Q = true;
    }

    @Override // x2a
    public final void d(boolean z) {
        xp3 xp3Var = this.a0;
        xp3Var.c.G = true;
        xp3Var.d.N(this.a0.a, c());
        xp3 xp3Var2 = this.a0;
        xp3Var2.d.K = false;
        xp3Var2.K.K = false;
        yp3 yp3Var = this.d0;
        yp3Var.c5(false, true);
        this.a0.a.setClipChildren(true);
        this.a0.a.invalidate();
        this.a0.d.f();
        this.a0.K.f();
        this.a0.a.K1(null, 0.0f, z);
        yp3Var.H = false;
        this.b0.requestLayout();
        if (!c()) {
            yp3Var.U = true;
            if (yp3Var.R != 0.0f) {
                yp3Var.V = true;
            }
            View view = yp3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        fp3 fp3Var = yp3Var.G0;
        if (fp3Var != null) {
            fp3Var.S();
        }
        yp3Var.A5(false, true);
        yp3Var.g3();
        yp3Var.y5();
    }

    @Override // x2a
    public final void e(boolean z) {
        da5 da5Var;
        int i;
        yp3 yp3Var = this.d0;
        yp3Var.H = true;
        yp3Var.I = z;
        this.b0.requestLayout();
        xp3 xp3Var = yp3Var.i0[0];
        this.a0 = xp3Var;
        if (xp3Var.J == null) {
            xp3Var.J = new oo3(this.c0, null);
            da5Var = ((e) yp3Var).glassEngine;
            da5Var.b(this.a0.J);
            this.a0.J.setLayoutManager(new po3(this, this.a0));
            xp3 xp3Var2 = this.a0;
            int i2 = this.a0.s;
            int i3 = yp3Var.b3;
            boolean z2 = yp3Var.q2;
            ArrayList arrayList = yp3Var.N2;
            i = ((e) yp3Var).currentAccount;
            xp3Var2.K = new jq3(yp3Var, this.c0, i2, i3, z2, arrayList, i, yp3Var.K);
            xp3 xp3Var3 = this.a0;
            jq3 jq3Var = xp3Var3.K;
            jq3Var.W = true;
            xp3Var3.J.setAdapter(jq3Var);
            xp3 xp3Var4 = this.a0;
            xp3Var4.addView(xp3Var4.J);
        }
        if (!z) {
            yp3Var.U = false;
            qo9 O = this.a0.a.O((yp3Var.F3() && this.a0.s == 0) ? 1 : 0, false);
            yp3Var.e5((O == null || O.a.getTop() < this.a0.a.getPaddingTop()) ? -yp3Var.x3() : 0.0f);
        }
        this.a0.a.I0();
        xp3 xp3Var5 = this.a0;
        jq3 jq3Var2 = xp3Var5.K;
        jq3Var2.h = xp3Var5.s;
        jq3Var2.f();
        xp3 xp3Var6 = this.a0;
        xp3Var6.d.N(xp3Var6.a, false);
        xp3 xp3Var7 = this.a0;
        xp3Var7.d.K = true;
        xp3Var7.K.K = true;
        xp3Var7.c.H = false;
        yp3Var.c5(true, true);
        yp3Var.I3(this.W);
        this.a0.d.f();
        this.a0.K.f();
        float f = yp3Var.R;
        if (z) {
            f = -f;
        }
        xp3 xp3Var8 = this.a0;
        xp3Var8.a.K1(xp3Var8.J, f, false);
        this.a0.a.setClipChildren(false);
        this.a0.a.I0();
        yp3Var.g3();
        yp3Var.y5();
    }

    @Override // x2a
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        yp3 yp3Var = this.d0;
        aVar = ((e) yp3Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) yp3Var).actionBar;
        return aVar2.getOccupyStatusBar();
    }

    @Override // x2a
    public final void setOpenProgress(float f) {
        a aVar;
        a aVar2;
        up3 up3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        boolean z = f > 0.0f;
        if (this.W != z) {
            this.W = z;
        }
        yp3 yp3Var = this.d0;
        View view = yp3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) yp3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) yp3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) yp3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) yp3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) yp3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) yp3Var).actionBar;
            aVar3.getBackButton().setAlpha(f != 1.0f ? 1.0f : 0.0f);
        }
        if (yp3Var.b3 != 0 || yp3Var.d3 != 0) {
            Paint paint = yp3Var.k1;
            int i = fqd.X5;
            paint.setColor(fr2.f(f, yp3Var.getThemedColor(i), yp3Var.getThemedColor(i)));
        }
        xp3 xp3Var = this.a0;
        if (xp3Var != null) {
            xp3Var.a.setOpenRightFragmentProgress(f);
        }
        yp3Var.f3();
        yp3Var.k3();
        yp3Var.X2();
        yp3Var.h3();
        xp3 xp3Var2 = yp3Var.i0[0];
        if (xp3Var2 != null && (up3Var = xp3Var2.a) != null) {
            up3Var.requestLayout();
        }
        View view2 = yp3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
