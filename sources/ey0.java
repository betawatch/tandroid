// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ey0 extends o32 {
    public final /* synthetic */ byte g0;
    public final /* synthetic */ Object h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey0(byte b, Context context, Object obj) {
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
                ny0 ny0Var = (ny0) obj;
                jy0 jy0Var = ny0Var.q0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!nm.S1()) {
                    Point point = nm.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !ny0Var.h0 && ny0Var.Y0) {
                            ny0Var.K = true;
                            setOffsetY(f);
                            ny0Var.K = false;
                            ny0Var.Y0 = false;
                        }
                        if (!ny0Var.i0 && nm.S1() && !nm.E && !nm.R1()) {
                            Point point2 = nm.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!ny0Var.i0) {
                            size = (size - nm.m) - a.getCurrentActionBarHeight();
                        }
                        if (jy0Var != null && jy0Var.getTotalHeight() > 0) {
                            size -= jy0Var.getTotalHeight();
                        }
                        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(24.0f) + size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = (size2 / 5) << 1;
                if (i3 < 0) {
                }
                f = i3;
                if (getOffsetY() != f) {
                    ny0Var.K = true;
                    setOffsetY(f);
                    ny0Var.K = false;
                    ny0Var.Y0 = false;
                }
                if (!ny0Var.i0) {
                    Point point22 = nm.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!ny0Var.i0) {
                }
                if (jy0Var != null) {
                    size -= jy0Var.getTotalHeight();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(24.0f) + size, TLObject.FLAG_30));
            default:
                p32 p32Var = (p32) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - p32Var.d.N0()) - nm.M(84.0f)) + p32Var.e0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((ny0) this.h0).K) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // o32, android.view.View
    public final void setTranslationY(float f) {
        switch (this.g0) {
            case 0:
                super.setTranslationY(f);
                ny0 ny0Var = (ny0) this.h0;
                ur0 ur0Var = ny0Var.r0;
                if (ur0Var != null) {
                    ur0Var.setTranslationY(nm.M(24.0f) + f);
                }
                FrameLayout frameLayout = ny0Var.u0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(ny0Var.x.getTranslationY() + nm.Y1(ny0Var.k0, a.getCurrentActionBarHeight() - nm.M(24.0f), nm.M(70.0f) + ny0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
