// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jz0 extends t52 {
    public final /* synthetic */ byte g0;
    public final /* synthetic */ Object h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jz0(byte b, Context context, Object obj) {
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
                sz0 sz0Var = (sz0) obj;
                oz0 oz0Var = sz0Var.q0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!cn.S1()) {
                    Point point = cn.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !sz0Var.h0 && sz0Var.Y0) {
                            sz0Var.K = true;
                            setOffsetY(f);
                            sz0Var.K = false;
                            sz0Var.Y0 = false;
                        }
                        if (!sz0Var.i0 && cn.S1() && !cn.E && !cn.R1()) {
                            Point point2 = cn.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!sz0Var.i0) {
                            size = (size - cn.m) - a.getCurrentActionBarHeight();
                        }
                        if (oz0Var != null && oz0Var.getTotalHeight() > 0) {
                            size -= oz0Var.getTotalHeight();
                        }
                        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(24.0f) + size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = (size2 / 5) << 1;
                if (i3 < 0) {
                }
                f = i3;
                if (getOffsetY() != f) {
                    sz0Var.K = true;
                    setOffsetY(f);
                    sz0Var.K = false;
                    sz0Var.Y0 = false;
                }
                if (!sz0Var.i0) {
                    Point point22 = cn.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!sz0Var.i0) {
                }
                if (oz0Var != null) {
                    size -= oz0Var.getTotalHeight();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(24.0f) + size, TLObject.FLAG_30));
            default:
                u52 u52Var = (u52) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - u52Var.d.N0()) - cn.M(84.0f)) + u52Var.e0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((sz0) this.h0).K) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // t52, android.view.View
    public final void setTranslationY(float f) {
        switch (this.g0) {
            case 0:
                super.setTranslationY(f);
                sz0 sz0Var = (sz0) this.h0;
                xs0 xs0Var = sz0Var.r0;
                if (xs0Var != null) {
                    xs0Var.setTranslationY(cn.M(24.0f) + f);
                }
                FrameLayout frameLayout = sz0Var.u0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(sz0Var.x.getTranslationY() + cn.Y1(sz0Var.k0, a.getCurrentActionBarHeight() - cn.M(24.0f), cn.M(70.0f) + sz0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
