// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h32 extends x12 {
    public eu J;
    public int K;
    public lr0 L;
    public xy0 M;
    public byte N;
    public su2 O;

    @Override // x12
    public final void N(int i, int i2) {
        eu euVar = this.J;
        xy0 xy0Var = this.M;
        j22 j22Var = this.d;
        if (j22Var.m()) {
            this.N = (byte) 4;
        } else if (j22Var.o()) {
            this.N = (byte) 4;
        } else {
            this.N = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = j22Var.N0();
        int M = ((i - gl.M(12.0f)) - gl.M(10.0f)) / this.N;
        if (this.K != M) {
            this.K = M;
            xy0Var.f();
        }
        this.L.x1(Math.max(1, ((this.N - 1) * gl.M(5.0f)) + (M * this.N)));
        ((ArrayList) xy0Var.e).size();
        j22Var.N0();
        int M2 = (j22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - gl.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (euVar.getPaddingTop() != M2) {
            euVar.setPadding(gl.M(6.0f), M2, gl.M(6.0f), gl.M(48.0f));
        }
    }

    @Override // x12
    public final void T(x12 x12Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(ve6.M0(2131745383, null));
        this.L.g1(0, 0);
    }

    @Override // x12
    public final void V() {
        this.J.C0(0);
    }

    @Override // x12
    public int getCurrentItemTop() {
        eu euVar = this.J;
        if (euVar.getChildCount() <= 0) {
            euVar.setTopGlowOffset(euVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = euVar.getChildAt(0);
        db9 db9Var = (db9) euVar.H(childAt);
        int top = childAt.getTop();
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || db9Var == null || db9Var.b() != 0) {
            top = M;
        }
        euVar.setTopGlowOffset(top);
        return top;
    }

    @Override // x12
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override // x12
    public int getListTopPadding() {
        return this.J.getPaddingTop();
    }

    @Override // x12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // x12
    public final int q() {
        return 1;
    }

    public void setDelegate(su2 su2Var) {
        this.O = su2Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
