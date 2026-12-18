// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ky0 extends w42 {
    public final /* synthetic */ byte g0;
    public final /* synthetic */ Object h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ky0(byte b, Context context, Object obj) {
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
                ty0 ty0Var = (ty0) obj;
                py0 py0Var = ty0Var.q0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!cm.R1()) {
                    Point point = cm.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !ty0Var.h0 && ty0Var.Y0) {
                            ty0Var.K = true;
                            setOffsetY(f);
                            ty0Var.K = false;
                            ty0Var.Y0 = false;
                        }
                        if (!ty0Var.i0 && cm.R1() && !cm.E && !cm.Q1()) {
                            Point point2 = cm.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!ty0Var.i0) {
                            size = (size - cm.m) - a.getCurrentActionBarHeight();
                        }
                        if (py0Var != null && py0Var.getTotalHeight() > 0) {
                            size -= py0Var.getTotalHeight();
                        }
                        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(24.0f) + size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = (size2 / 5) << 1;
                if (i3 < 0) {
                }
                f = i3;
                if (getOffsetY() != f) {
                    ty0Var.K = true;
                    setOffsetY(f);
                    ty0Var.K = false;
                    ty0Var.Y0 = false;
                }
                if (!ty0Var.i0) {
                    Point point22 = cm.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!ty0Var.i0) {
                }
                if (py0Var != null) {
                    size -= py0Var.getTotalHeight();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(24.0f) + size, TLObject.FLAG_30));
            default:
                x42 x42Var = (x42) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - x42Var.d.N0()) - cm.M(84.0f)) + x42Var.e0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((ty0) this.h0).K) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // w42, android.view.View
    public final void setTranslationY(float f) {
        switch (this.g0) {
            case 0:
                super.setTranslationY(f);
                ty0 ty0Var = (ty0) this.h0;
                xr0 xr0Var = ty0Var.r0;
                if (xr0Var != null) {
                    xr0Var.setTranslationY(cm.M(24.0f) + f);
                }
                FrameLayout frameLayout = ty0Var.u0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(ty0Var.x.getTranslationY() + cm.X1(ty0Var.k0, a.getCurrentActionBarHeight() - cm.M(24.0f), cm.M(70.0f) + ty0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
