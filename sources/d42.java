// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d42 extends t22 {
    public cv J;
    public int K;
    public is0 L;
    public uz0 M;
    public byte N;
    public vv2 O;

    @Override // t22
    public final void N(int i, int i2) {
        cv cvVar = this.J;
        uz0 uz0Var = this.M;
        f32 f32Var = this.d;
        if (f32Var.m()) {
            this.N = (byte) 4;
        } else if (f32Var.o()) {
            this.N = (byte) 4;
        } else {
            this.N = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = f32Var.N0();
        int M = ((i - bm.M(12.0f)) - bm.M(10.0f)) / this.N;
        if (this.K != M) {
            this.K = M;
            uz0Var.f();
        }
        this.L.x1(Math.max(1, ((this.N - 1) * bm.M(5.0f)) + (M * this.N)));
        ((ArrayList) uz0Var.e).size();
        f32Var.N0();
        int M2 = (f32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (cvVar.getPaddingTop() != M2) {
            cvVar.setPadding(bm.M(6.0f), M2, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override // t22
    public final void T(t22 t22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(kh6.M0(2131745327, null));
        this.L.g1(0, 0);
    }

    @Override // t22
    public final void V() {
        this.J.C0(0);
    }

    @Override // t22
    public int getCurrentItemTop() {
        cv cvVar = this.J;
        if (cvVar.getChildCount() <= 0) {
            cvVar.setTopGlowOffset(cvVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = cvVar.getChildAt(0);
        re9 re9Var = (re9) cvVar.H(childAt);
        int top = childAt.getTop();
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || re9Var == null || re9Var.b() != 0) {
            top = M;
        }
        cvVar.setTopGlowOffset(top);
        return top;
    }

    @Override // t22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // t22
    public int getListTopPadding() {
        return this.J.getPaddingTop();
    }

    @Override // t22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // t22
    public final int q() {
        return 1;
    }

    public void setDelegate(vv2 vv2Var) {
        this.O = vv2Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
