// default package

import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n32 extends g22 {
    public fv n;
    public int r;
    public as0 s;
    public lz0 w;
    public byte x;
    public uu2 y;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // g22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int i3;
        int L;
        fv fvVar = this.n;
        lz0 lz0Var = this.w;
        if (hm.O1()) {
            this.x = (byte) 4;
        } else {
            Point point = hm.q;
            if (point.x > point.y) {
                this.x = (byte) 4;
            } else {
                this.x = (byte) 3;
            }
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        int L2 = ((i - hm.L(12.0f)) - hm.L(10.0f)) / this.x;
        if (this.r != L2) {
            this.r = L2;
            lz0Var.f();
        }
        this.s.x1(Math.max(1, ((this.x - 1) * hm.L(5.0f)) + (L2 * this.x)));
        ((ArrayList) lz0Var.e).size();
        a.getCurrentActionBarHeight();
        if (!hm.O1()) {
            Point point2 = hm.q;
            if (point2.x > point2.y) {
                i3 = (int) (i2 / 3.5f);
                L = i3 - hm.L(52.0f);
                if (L < 0) {
                    L = 0;
                }
                if (fvVar.getPaddingTop() == L) {
                    fvVar.setPadding(hm.L(6.0f), L, hm.L(6.0f), hm.L(48.0f));
                    return;
                }
                return;
            }
        }
        i3 = (i2 / 5) << 1;
        L = i3 - hm.L(52.0f);
        if (L < 0) {
        }
        if (fvVar.getPaddingTop() == L) {
        }
    }

    @Override // g22
    public final void H(g22 g22Var) {
        o22 o22Var = this.b;
        try {
            o22Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        o22Var.U2.setTitle(nd6.M0(2131745359, null));
        this.s.g1(0, 0);
    }

    @Override // g22
    public final void J() {
        this.n.A0(0);
    }

    @Override // g22
    public int getCurrentItemTop() {
        fv fvVar = this.n;
        if (fvVar.getChildCount() <= 0) {
            fvVar.setTopGlowOffset(fvVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = fvVar.getChildAt(0);
        e99 e99Var = (e99) fvVar.H(childAt);
        int top = childAt.getTop();
        int L = hm.L(7.0f);
        if (top < hm.L(7.0f) || e99Var == null || e99Var.b() != 0) {
            top = L;
        }
        fvVar.setTopGlowOffset(top);
        return top;
    }

    @Override // g22
    public int getFirstOffset() {
        return hm.L(56.0f) + getListTopPadding();
    }

    @Override // g22
    public int getListTopPadding() {
        return this.n.getPaddingTop();
    }

    @Override // g22
    public final int j() {
        return 1;
    }

    public void setDelegate(uu2 uu2Var) {
        this.y = uu2Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }
}
