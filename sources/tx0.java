// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class tx0 extends l22 {
    public final /* synthetic */ byte g0;
    public final /* synthetic */ Object h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tx0(byte b, Context context, Object obj) {
        super(context);
        this.g0 = b;
        this.h0 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int size;
        byte b = this.g0;
        Object obj = this.h0;
        switch (b) {
            case 0:
                cy0 cy0Var = (cy0) obj;
                yx0 yx0Var = cy0Var.q0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!pm.S1()) {
                    Point point = pm.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !cy0Var.h0 && cy0Var.Y0) {
                            cy0Var.K = true;
                            setOffsetY(f);
                            cy0Var.K = false;
                            cy0Var.Y0 = false;
                        }
                        if (!cy0Var.i0 && pm.S1() && !pm.E && !pm.R1()) {
                            Point point2 = pm.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!cy0Var.i0) {
                            size = (size - pm.m) - a.getCurrentActionBarHeight();
                        }
                        if (yx0Var != null && yx0Var.getTotalHeight() > 0) {
                            size -= yx0Var.getTotalHeight();
                        }
                        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(24.0f) + size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = (size2 / 5) << 1;
                if (i3 < 0) {
                }
                f = i3;
                if (getOffsetY() != f) {
                    cy0Var.K = true;
                    setOffsetY(f);
                    cy0Var.K = false;
                    cy0Var.Y0 = false;
                }
                if (!cy0Var.i0) {
                    Point point22 = pm.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!cy0Var.i0) {
                }
                if (yx0Var != null) {
                    size -= yx0Var.getTotalHeight();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(24.0f) + size, TLObject.FLAG_30));
            default:
                m22 m22Var = (m22) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - m22Var.d.N0()) - pm.M(84.0f)) + m22Var.e0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((cy0) this.h0).K) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // l22, android.view.View
    public final void setTranslationY(float f) {
        switch (this.g0) {
            case 0:
                super.setTranslationY(f);
                cy0 cy0Var = (cy0) this.h0;
                mr0 mr0Var = cy0Var.r0;
                if (mr0Var != null) {
                    mr0Var.setTranslationY(pm.M(24.0f) + f);
                }
                FrameLayout frameLayout = cy0Var.u0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(cy0Var.x.getTranslationY() + pm.Y1(cy0Var.k0, a.getCurrentActionBarHeight() - pm.M(24.0f), pm.M(70.0f) + cy0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
