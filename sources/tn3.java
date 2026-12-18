// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tn3 extends n2a {
    public boolean W;
    public ap3 a0;
    public final /* synthetic */ uo3 b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ bp3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn3(bp3 bp3Var, Context context, uo3 uo3Var, Context context2) {
        super(context);
        this.d0 = bp3Var;
        this.b0 = uo3Var;
        this.c0 = context2;
        this.e = 0.0f;
        this.n = new ro((int[]) null);
        this.Q = true;
    }

    @Override // n2a
    public final void d(boolean z) {
        ap3 ap3Var = this.a0;
        ap3Var.c.G = true;
        ap3Var.d.N(this.a0.a, c());
        ap3 ap3Var2 = this.a0;
        ap3Var2.d.K = false;
        ap3Var2.K.K = false;
        bp3 bp3Var = this.d0;
        bp3Var.c5(false, true);
        this.a0.a.setClipChildren(true);
        this.a0.a.invalidate();
        this.a0.d.f();
        this.a0.K.f();
        this.a0.a.I1(null, 0.0f, z);
        bp3Var.H = false;
        this.b0.requestLayout();
        if (!c()) {
            bp3Var.U = true;
            if (bp3Var.R != 0.0f) {
                bp3Var.V = true;
            }
            View view = bp3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        io3 io3Var = bp3Var.G0;
        if (io3Var != null) {
            io3Var.S();
        }
        bp3Var.B5(false, true);
        bp3Var.g3();
        bp3Var.z5();
    }

    @Override // n2a
    public final void e(boolean z) {
        b95 b95Var;
        int i;
        bp3 bp3Var = this.d0;
        bp3Var.H = true;
        bp3Var.I = z;
        this.b0.requestLayout();
        ap3 ap3Var = bp3Var.i0[0];
        this.a0 = ap3Var;
        if (ap3Var.J == null) {
            ap3Var.J = new rn3(this.c0, null);
            b95Var = ((e) bp3Var).glassEngine;
            b95Var.b(this.a0.J);
            this.a0.J.setLayoutManager(new sn3(this, this.a0));
            ap3 ap3Var2 = this.a0;
            int i2 = this.a0.s;
            int i3 = bp3Var.b3;
            boolean z2 = bp3Var.q2;
            ArrayList arrayList = bp3Var.N2;
            i = ((e) bp3Var).currentAccount;
            ap3Var2.K = new mp3(bp3Var, this.c0, i2, i3, z2, arrayList, i, bp3Var.K);
            ap3 ap3Var3 = this.a0;
            mp3 mp3Var = ap3Var3.K;
            mp3Var.W = true;
            ap3Var3.J.setAdapter(mp3Var);
            ap3 ap3Var4 = this.a0;
            ap3Var4.addView(ap3Var4.J);
        }
        if (!z) {
            bp3Var.U = false;
            co9 O = this.a0.a.O((bp3Var.F3() && this.a0.s == 0) ? 1 : 0, false);
            bp3Var.e5((O == null || O.a.getTop() < this.a0.a.getPaddingTop()) ? -bp3Var.x3() : 0.0f);
        }
        this.a0.a.I0();
        ap3 ap3Var5 = this.a0;
        mp3 mp3Var2 = ap3Var5.K;
        mp3Var2.h = ap3Var5.s;
        mp3Var2.f();
        ap3 ap3Var6 = this.a0;
        ap3Var6.d.N(ap3Var6.a, false);
        ap3 ap3Var7 = this.a0;
        ap3Var7.d.K = true;
        ap3Var7.K.K = true;
        ap3Var7.c.H = false;
        bp3Var.c5(true, true);
        bp3Var.I3(this.W);
        this.a0.d.f();
        this.a0.K.f();
        float f = bp3Var.R;
        if (z) {
            f = -f;
        }
        ap3 ap3Var8 = this.a0;
        ap3Var8.a.I1(ap3Var8.J, f, false);
        this.a0.a.setClipChildren(false);
        this.a0.a.I0();
        bp3Var.g3();
        bp3Var.z5();
    }

    @Override // n2a
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        bp3 bp3Var = this.d0;
        aVar = ((e) bp3Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) bp3Var).actionBar;
        return aVar2.getOccupyStatusBar();
    }

    @Override // n2a
    public final void setOpenProgress(float f) {
        a aVar;
        a aVar2;
        xo3 xo3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        boolean z = f > 0.0f;
        if (this.W != z) {
            this.W = z;
        }
        bp3 bp3Var = this.d0;
        View view = bp3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) bp3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) bp3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) bp3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) bp3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) bp3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) bp3Var).actionBar;
            aVar3.getBackButton().setAlpha(f != 1.0f ? 1.0f : 0.0f);
        }
        if (bp3Var.b3 != 0 || bp3Var.d3 != 0) {
            Paint paint = bp3Var.k1;
            int i = j6c.X5;
            paint.setColor(lq2.f(f, bp3Var.getThemedColor(i), bp3Var.getThemedColor(i)));
        }
        ap3 ap3Var = this.a0;
        if (ap3Var != null) {
            ap3Var.a.setOpenRightFragmentProgress(f);
        }
        bp3Var.f3();
        bp3Var.k3();
        bp3Var.X2();
        bp3Var.h3();
        ap3 ap3Var2 = bp3Var.i0[0];
        if (ap3Var2 != null && (xo3Var = ap3Var2.a) != null) {
            xo3Var.requestLayout();
        }
        View view2 = bp3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
