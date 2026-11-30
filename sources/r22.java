// default package

import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r22 extends k12 {
    public fu n;
    public int r;
    public ar0 s;
    public my0 w;
    public byte x;
    public yt2 y;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // k12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int i3;
        int M;
        fu fuVar = this.n;
        my0 my0Var = this.w;
        if (hl.P1()) {
            this.x = (byte) 4;
        } else {
            Point point = hl.q;
            if (point.x > point.y) {
                this.x = (byte) 4;
            } else {
                this.x = (byte) 3;
            }
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        int M2 = ((i - hl.M(12.0f)) - hl.M(10.0f)) / this.x;
        if (this.r != M2) {
            this.r = M2;
            my0Var.f();
        }
        this.s.x1(Math.max(1, ((this.x - 1) * hl.M(5.0f)) + (M2 * this.x)));
        ((ArrayList) my0Var.e).size();
        a.getCurrentActionBarHeight();
        if (!hl.P1()) {
            Point point2 = hl.q;
            if (point2.x > point2.y) {
                i3 = (int) (i2 / 3.5f);
                M = i3 - hl.M(52.0f);
                if (M < 0) {
                    M = 0;
                }
                if (fuVar.getPaddingTop() == M) {
                    fuVar.setPadding(hl.M(6.0f), M, hl.M(6.0f), hl.M(48.0f));
                    return;
                }
                return;
            }
        }
        i3 = (i2 / 5) << 1;
        M = i3 - hl.M(52.0f);
        if (M < 0) {
        }
        if (fuVar.getPaddingTop() == M) {
        }
    }

    @Override // k12
    public final void H(k12 k12Var) {
        s12 s12Var = this.b;
        try {
            s12Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        s12Var.U2.setTitle(xd6.M0(2131745383, null));
        this.s.g1(0, 0);
    }

    @Override // k12
    public final void J() {
        this.n.B0(0);
    }

    @Override // k12
    public int getCurrentItemTop() {
        fu fuVar = this.n;
        if (fuVar.getChildCount() <= 0) {
            fuVar.setTopGlowOffset(fuVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = fuVar.getChildAt(0);
        ba9 ba9Var = (ba9) fuVar.H(childAt);
        int top = childAt.getTop();
        int M = hl.M(7.0f);
        if (top < hl.M(7.0f) || ba9Var == null || ba9Var.b() != 0) {
            top = M;
        }
        fuVar.setTopGlowOffset(top);
        return top;
    }

    @Override // k12
    public int getFirstOffset() {
        return hl.M(56.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return this.n.getPaddingTop();
    }

    @Override // k12
    public final int j() {
        return 1;
    }

    public void setDelegate(yt2 yt2Var) {
        this.y = yt2Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }
}
