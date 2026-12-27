// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q52 extends g42 {
    public cw M;
    public int N;
    public o52 O;
    public c11 P;
    public byte Q;
    public fy2 R;

    @Override // g42
    public final void L(int i, int i2) {
        cw cwVar = this.M;
        c11 c11Var = this.P;
        s42 s42Var = this.d;
        if (s42Var.m()) {
            this.Q = (byte) 4;
        } else if (s42Var.o()) {
            this.Q = (byte) 4;
        } else {
            this.Q = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = s42Var.N0();
        int M = ((i - an.M(12.0f)) - an.M(10.0f)) / this.Q;
        if (this.N != M) {
            this.N = M;
            c11Var.f();
        }
        this.O.x1(Math.max(1, ((this.Q - 1) * an.M(5.0f)) + (M * this.Q)));
        ((ArrayList) c11Var.e).size();
        s42Var.N0();
        int M2 = (s42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - an.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (cwVar.getPaddingTop() != M2) {
            cwVar.setPadding(an.M(6.0f), M2, an.M(6.0f), an.M(48.0f));
        }
    }

    @Override // g42
    public final void T(g42 g42Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(oo6.M0(2131745219, null));
        this.O.g1(0, 0);
    }

    @Override // g42
    public final void V() {
        this.M.E0(0);
    }

    @Override // g42
    public int getCurrentItemTop() {
        cw cwVar = this.M;
        if (cwVar.getChildCount() <= 0) {
            cwVar.setTopGlowOffset(cwVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = cwVar.getChildAt(0);
        zm9 zm9Var = (zm9) cwVar.J(childAt);
        int top = childAt.getTop();
        int M = an.M(7.0f);
        if (top < an.M(7.0f) || zm9Var == null || zm9Var.b() != 0) {
            top = M;
        }
        cwVar.setTopGlowOffset(top);
        return top;
    }

    @Override // g42
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
    }

    @Override // g42
    public int getListTopPadding() {
        return this.M.getPaddingTop();
    }

    @Override // g42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // g42
    public final int r() {
        return 1;
    }

    public void setDelegate(fy2 fy2Var) {
        this.R = fy2Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
