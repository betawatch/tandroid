// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d22 extends t02 {
    public pv M;
    public int N;
    public b22 O;
    public oq0 P;
    public byte Q;
    public dt2 R;

    @Override // t02
    public final void M(int i, int i2) {
        pv pvVar = this.M;
        oq0 oq0Var = this.P;
        f12 f12Var = this.d;
        if (f12Var.m()) {
            this.Q = (byte) 4;
        } else if (f12Var.o()) {
            this.Q = (byte) 4;
        } else {
            this.Q = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = f12Var.N0();
        int M = ((i - pm.M(12.0f)) - pm.M(10.0f)) / this.Q;
        if (this.N != M) {
            this.N = M;
            oq0Var.f();
        }
        this.O.x1(Math.max(1, ((this.Q - 1) * pm.M(5.0f)) + (M * this.Q)));
        ((ArrayList) oq0Var.d).size();
        f12Var.N0();
        int M2 = (f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (pvVar.getPaddingTop() != M2) {
            pvVar.setPadding(pm.M(6.0f), M2, pm.M(6.0f), pm.M(48.0f));
        }
    }

    @Override // t02
    public final void T(t02 t02Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(md6.M0(2131745186, null));
        this.O.g1(0, 0);
    }

    @Override // t02
    public final void V() {
        this.M.E0(0);
    }

    @Override // t02
    public int getCurrentItemTop() {
        pv pvVar = this.M;
        if (pvVar.getChildCount() <= 0) {
            pvVar.setTopGlowOffset(pvVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = pvVar.getChildAt(0);
        k79 k79Var = (k79) pvVar.J(childAt);
        int top = childAt.getTop();
        int M = pm.M(7.0f);
        if (top < pm.M(7.0f) || k79Var == null || k79Var.b() != 0) {
            top = M;
        }
        pvVar.setTopGlowOffset(top);
        return top;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override // t02
    public int getListTopPadding() {
        return this.M.getPaddingTop();
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // t02
    public final int r() {
        return 1;
    }

    public void setDelegate(dt2 dt2Var) {
        this.R = dt2Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
