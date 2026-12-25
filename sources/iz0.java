// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class iz0 extends r52 {
    public final /* synthetic */ byte g0;
    public final /* synthetic */ Object h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iz0(byte b, Context context, Object obj) {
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
                rz0 rz0Var = (rz0) obj;
                nz0 nz0Var = rz0Var.q0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!cn.S1()) {
                    Point point = cn.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !rz0Var.h0 && rz0Var.Y0) {
                            rz0Var.K = true;
                            setOffsetY(f);
                            rz0Var.K = false;
                            rz0Var.Y0 = false;
                        }
                        if (!rz0Var.i0 && cn.S1() && !cn.E && !cn.R1()) {
                            Point point2 = cn.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!rz0Var.i0) {
                            size = (size - cn.m) - a.getCurrentActionBarHeight();
                        }
                        if (nz0Var != null && nz0Var.getTotalHeight() > 0) {
                            size -= nz0Var.getTotalHeight();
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
                    rz0Var.K = true;
                    setOffsetY(f);
                    rz0Var.K = false;
                    rz0Var.Y0 = false;
                }
                if (!rz0Var.i0) {
                    Point point22 = cn.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!rz0Var.i0) {
                }
                if (nz0Var != null) {
                    size -= nz0Var.getTotalHeight();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(24.0f) + size, TLObject.FLAG_30));
            default:
                s52 s52Var = (s52) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - s52Var.d.N0()) - cn.M(84.0f)) + s52Var.e0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((rz0) this.h0).K) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // r52, android.view.View
    public final void setTranslationY(float f) {
        switch (this.g0) {
            case 0:
                super.setTranslationY(f);
                rz0 rz0Var = (rz0) this.h0;
                ws0 ws0Var = rz0Var.r0;
                if (ws0Var != null) {
                    ws0Var.setTranslationY(cn.M(24.0f) + f);
                }
                FrameLayout frameLayout = rz0Var.u0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(rz0Var.x.getTranslationY() + cn.Y1(rz0Var.k0, a.getCurrentActionBarHeight() - cn.M(24.0f), cn.M(70.0f) + rz0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
