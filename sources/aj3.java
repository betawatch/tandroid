// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class aj3 extends cm9 {
    public boolean W;
    public ck3 a0;
    public final /* synthetic */ wj3 b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ dk3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj3(dk3 dk3Var, Context context, wj3 wj3Var, Context context2) {
        super(context);
        this.d0 = dk3Var;
        this.b0 = wj3Var;
        this.c0 = context2;
        this.e = 0.0f;
        this.n = new ep((int[]) null);
        this.Q = true;
    }

    @Override // cm9
    public final void d(boolean z) {
        ck3 ck3Var = this.a0;
        ck3Var.c.G = true;
        ck3Var.d.N(this.a0.a, c());
        ck3 ck3Var2 = this.a0;
        ck3Var2.d.K = false;
        ck3Var2.K.K = false;
        dk3 dk3Var = this.d0;
        dk3Var.c5(false, true);
        this.a0.a.setClipChildren(true);
        this.a0.a.invalidate();
        this.a0.d.f();
        this.a0.K.f();
        this.a0.a.K1(null, 0.0f, z);
        dk3Var.H = false;
        this.b0.requestLayout();
        if (!c()) {
            dk3Var.U = true;
            if (dk3Var.R != 0.0f) {
                dk3Var.V = true;
            }
            View view = dk3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        mj3 mj3Var = dk3Var.G0;
        if (mj3Var != null) {
            mj3Var.S();
        }
        dk3Var.C5(false, true);
        dk3Var.g3();
        dk3Var.A5();
    }

    @Override // cm9
    public final void e(boolean z) {
        n15 n15Var;
        int i;
        dk3 dk3Var = this.d0;
        dk3Var.H = true;
        dk3Var.I = z;
        this.b0.requestLayout();
        ck3 ck3Var = dk3Var.i0[0];
        this.a0 = ck3Var;
        if (ck3Var.J == null) {
            ck3Var.J = new yi3(this.c0, null);
            n15Var = ((e) dk3Var).glassEngine;
            n15Var.b(this.a0.J);
            this.a0.J.setLayoutManager(new zi3(this, this.a0));
            ck3 ck3Var2 = this.a0;
            int i2 = this.a0.s;
            int i3 = dk3Var.b3;
            boolean z2 = dk3Var.q2;
            ArrayList arrayList = dk3Var.N2;
            i = ((e) dk3Var).currentAccount;
            ck3Var2.K = new ok3(dk3Var, this.c0, i2, i3, z2, arrayList, i, dk3Var.K);
            ck3 ck3Var3 = this.a0;
            ok3 ok3Var = ck3Var3.K;
            ok3Var.W = true;
            ck3Var3.J.setAdapter(ok3Var);
            ck3 ck3Var4 = this.a0;
            ck3Var4.addView(ck3Var4.J);
        }
        if (!z) {
            dk3Var.U = false;
            z89 O = this.a0.a.O((dk3Var.F3() && this.a0.s == 0) ? 1 : 0, false);
            dk3Var.f5((O == null || O.a.getTop() < this.a0.a.getPaddingTop()) ? -dk3Var.x3() : 0.0f);
        }
        this.a0.a.I0();
        ck3 ck3Var5 = this.a0;
        ok3 ok3Var2 = ck3Var5.K;
        ok3Var2.h = ck3Var5.s;
        ok3Var2.f();
        ck3 ck3Var6 = this.a0;
        ck3Var6.d.N(ck3Var6.a, false);
        ck3 ck3Var7 = this.a0;
        ck3Var7.d.K = true;
        ck3Var7.K.K = true;
        ck3Var7.c.H = false;
        dk3Var.c5(true, true);
        dk3Var.I3(this.W);
        this.a0.d.f();
        this.a0.K.f();
        float f = dk3Var.R;
        if (z) {
            f = -f;
        }
        ck3 ck3Var8 = this.a0;
        ck3Var8.a.K1(ck3Var8.J, f, false);
        this.a0.a.setClipChildren(false);
        this.a0.a.I0();
        dk3Var.g3();
        dk3Var.A5();
    }

    @Override // cm9
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        dk3 dk3Var = this.d0;
        aVar = ((e) dk3Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) dk3Var).actionBar;
        return aVar2.getOccupyStatusBar();
    }

    @Override // cm9
    public final void setOpenProgress(float f) {
        a aVar;
        a aVar2;
        zj3 zj3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        boolean z = f > 0.0f;
        if (this.W != z) {
            this.W = z;
        }
        dk3 dk3Var = this.d0;
        View view = dk3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) dk3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) dk3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) dk3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) dk3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) dk3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) dk3Var).actionBar;
            aVar3.getBackButton().setAlpha(f != 1.0f ? 1.0f : 0.0f);
        }
        if (dk3Var.b3 != 0 || dk3Var.d3 != 0) {
            Paint paint = dk3Var.k1;
            int i = eve.X5;
            paint.setColor(im2.f(f, dk3Var.getThemedColor(i), dk3Var.getThemedColor(i)));
        }
        ck3 ck3Var = this.a0;
        if (ck3Var != null) {
            ck3Var.a.setOpenRightFragmentProgress(f);
        }
        dk3Var.f3();
        dk3Var.k3();
        dk3Var.X2();
        dk3Var.h3();
        ck3 ck3Var2 = dk3Var.i0[0];
        if (ck3Var2 != null && (zj3Var = ck3Var2.a) != null) {
            zj3Var.requestLayout();
        }
        View view2 = dk3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
