// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u32 extends k22 {
    public ov M;
    public int N;
    public s32 O;
    public zq0 P;
    public byte Q;
    public pv2 R;

    @Override // k22
    public final void M(int i, int i2) {
        ov ovVar = this.M;
        zq0 zq0Var = this.P;
        w22 w22Var = this.d;
        if (w22Var.m()) {
            this.Q = (byte) 4;
        } else if (w22Var.o()) {
            this.Q = (byte) 4;
        } else {
            this.Q = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = w22Var.N0();
        int M = ((i - nm.M(12.0f)) - nm.M(10.0f)) / this.Q;
        if (this.N != M) {
            this.N = M;
            zq0Var.f();
        }
        this.O.x1(Math.max(1, ((this.Q - 1) * nm.M(5.0f)) + (M * this.Q)));
        ((ArrayList) zq0Var.d).size();
        w22Var.N0();
        int M2 = (w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - nm.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (ovVar.getPaddingTop() != M2) {
            ovVar.setPadding(nm.M(6.0f), M2, nm.M(6.0f), nm.M(48.0f));
        }
    }

    @Override // k22
    public final void T(k22 k22Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(fj6.M0(2131745186, null));
        this.O.g1(0, 0);
    }

    @Override // k22
    public final void W() {
        this.M.E0(0);
    }

    @Override // k22
    public int getCurrentItemTop() {
        ov ovVar = this.M;
        if (ovVar.getChildCount() <= 0) {
            ovVar.setTopGlowOffset(ovVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ovVar.getChildAt(0);
        mg9 mg9Var = (mg9) ovVar.J(childAt);
        int top = childAt.getTop();
        int M = nm.M(7.0f);
        if (top < nm.M(7.0f) || mg9Var == null || mg9Var.b() != 0) {
            top = M;
        }
        ovVar.setTopGlowOffset(top);
        return top;
    }

    @Override // k22
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return this.M.getPaddingTop();
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // k22
    public final int r() {
        return 1;
    }

    public void setDelegate(pv2 pv2Var) {
        this.R = pv2Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
