// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q22 extends g12 {
    public pv M;
    public int N;
    public o22 O;
    public rq0 P;
    public byte Q;
    public au2 R;

    @Override // g12
    public final void L(int i, int i2) {
        pv pvVar = this.M;
        rq0 rq0Var = this.P;
        s12 s12Var = this.d;
        if (s12Var.m()) {
            this.Q = (byte) 4;
        } else if (s12Var.o()) {
            this.Q = (byte) 4;
        } else {
            this.Q = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = s12Var.N0();
        int M = ((i - pm.M(12.0f)) - pm.M(10.0f)) / this.Q;
        if (this.N != M) {
            this.N = M;
            rq0Var.f();
        }
        this.O.x1(Math.max(1, ((this.Q - 1) * pm.M(5.0f)) + (M * this.Q)));
        ((ArrayList) rq0Var.d).size();
        s12Var.N0();
        int M2 = (s12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (pvVar.getPaddingTop() != M2) {
            pvVar.setPadding(pm.M(6.0f), M2, pm.M(6.0f), pm.M(48.0f));
        }
    }

    @Override // g12
    public final void T(g12 g12Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(rf6.M0(2131745186, null));
        this.O.g1(0, 0);
    }

    @Override // g12
    public final void V() {
        this.M.E0(0);
    }

    @Override // g12
    public int getCurrentItemTop() {
        pv pvVar = this.M;
        if (pvVar.getChildCount() <= 0) {
            pvVar.setTopGlowOffset(pvVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = pvVar.getChildAt(0);
        bb9 bb9Var = (bb9) pvVar.J(childAt);
        int top = childAt.getTop();
        int M = pm.M(7.0f);
        if (top < pm.M(7.0f) || bb9Var == null || bb9Var.b() != 0) {
            top = M;
        }
        pvVar.setTopGlowOffset(top);
        return top;
    }

    @Override // g12
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override // g12
    public int getListTopPadding() {
        return this.M.getPaddingTop();
    }

    @Override // g12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // g12
    public final int r() {
        return 1;
    }

    public void setDelegate(au2 au2Var) {
        this.R = au2Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
