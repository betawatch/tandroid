// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class px0 extends y12 {
    public final /* synthetic */ byte g0;
    public final /* synthetic */ Object h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ px0(byte b, Context context, Object obj) {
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
                xx0 xx0Var = (xx0) obj;
                tx0 tx0Var = xx0Var.q0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!pm.S1()) {
                    Point point = pm.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !xx0Var.h0 && xx0Var.Y0) {
                            xx0Var.K = true;
                            setOffsetY(f);
                            xx0Var.K = false;
                            xx0Var.Y0 = false;
                        }
                        if (!xx0Var.i0 && pm.S1() && !pm.E && !pm.R1()) {
                            Point point2 = pm.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!xx0Var.i0) {
                            size = (size - pm.m) - a.getCurrentActionBarHeight();
                        }
                        if (tx0Var != null && tx0Var.getTotalHeight() > 0) {
                            size -= tx0Var.getTotalHeight();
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
                    xx0Var.K = true;
                    setOffsetY(f);
                    xx0Var.K = false;
                    xx0Var.Y0 = false;
                }
                if (!xx0Var.i0) {
                    Point point22 = pm.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!xx0Var.i0) {
                }
                if (tx0Var != null) {
                    size -= tx0Var.getTotalHeight();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(24.0f) + size, TLObject.FLAG_30));
            default:
                z12 z12Var = (z12) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - z12Var.d.N0()) - pm.M(84.0f)) + z12Var.e0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((xx0) this.h0).K) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // y12, android.view.View
    public final void setTranslationY(float f) {
        switch (this.g0) {
            case 0:
                super.setTranslationY(f);
                xx0 xx0Var = (xx0) this.h0;
                jr0 jr0Var = xx0Var.r0;
                if (jr0Var != null) {
                    jr0Var.setTranslationY(pm.M(24.0f) + f);
                }
                FrameLayout frameLayout = xx0Var.u0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(xx0Var.x.getTranslationY() + pm.Y1(xx0Var.k0, a.getCurrentActionBarHeight() - pm.M(24.0f), pm.M(70.0f) + xx0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
