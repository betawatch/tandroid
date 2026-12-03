// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class lx0 extends q32 {
    public final /* synthetic */ byte d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lx0(byte b, Context context, Object obj) {
        super(context);
        this.d0 = b;
        this.e0 = obj;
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
        byte b = this.d0;
        Object obj = this.e0;
        switch (b) {
            case 0:
                ux0 ux0Var = (ux0) obj;
                qx0 qx0Var = ux0Var.n0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!ol.P1()) {
                    Point point = ol.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !ux0Var.e0 && ux0Var.V0) {
                            ux0Var.H = true;
                            setOffsetY(f);
                            ux0Var.H = false;
                            ux0Var.V0 = false;
                        }
                        if (!ux0Var.f0 && ol.P1() && !ol.E && !ol.O1()) {
                            Point point2 = ol.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!ux0Var.f0) {
                            size = (size - ol.m) - a.getCurrentActionBarHeight();
                        }
                        if (qx0Var != null && qx0Var.getTotalHeight() > 0) {
                            size -= qx0Var.getTotalHeight();
                        }
                        super.onMeasure(i, np8.E(24.0f, size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = (size2 / 5) << 1;
                if (i3 < 0) {
                }
                f = i3;
                if (getOffsetY() != f) {
                    ux0Var.H = true;
                    setOffsetY(f);
                    ux0Var.H = false;
                    ux0Var.V0 = false;
                }
                if (!ux0Var.f0) {
                    Point point22 = ol.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!ux0Var.f0) {
                }
                if (qx0Var != null) {
                    size -= qx0Var.getTotalHeight();
                }
                super.onMeasure(i, np8.E(24.0f, size, TLObject.FLAG_30));
            default:
                r32 r32Var = (r32) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - r32Var.d.N0()) - ol.M(84.0f)) + r32Var.b0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((ux0) this.e0).H) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // q32, android.view.View
    public final void setTranslationY(float f) {
        switch (this.d0) {
            case 0:
                super.setTranslationY(f);
                ux0 ux0Var = (ux0) this.e0;
                vq0 vq0Var = ux0Var.o0;
                if (vq0Var != null) {
                    vq0Var.setTranslationY(ol.M(24.0f) + f);
                }
                FrameLayout frameLayout = ux0Var.r0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(ux0Var.x.getTranslationY() + ol.V1(ux0Var.h0, a.getCurrentActionBarHeight() - ol.M(24.0f), ol.M(70.0f) + ux0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
