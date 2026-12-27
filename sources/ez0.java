// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ez0 extends l52 {
    public final /* synthetic */ byte g0;
    public final /* synthetic */ Object h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ez0(byte b, Context context, Object obj) {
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
                nz0 nz0Var = (nz0) obj;
                jz0 jz0Var = nz0Var.q0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!an.S1()) {
                    Point point = an.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !nz0Var.h0 && nz0Var.Y0) {
                            nz0Var.K = true;
                            setOffsetY(f);
                            nz0Var.K = false;
                            nz0Var.Y0 = false;
                        }
                        if (!nz0Var.i0 && an.S1() && !an.E && !an.R1()) {
                            Point point2 = an.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!nz0Var.i0) {
                            size = (size - an.m) - a.getCurrentActionBarHeight();
                        }
                        if (jz0Var != null && jz0Var.getTotalHeight() > 0) {
                            size -= jz0Var.getTotalHeight();
                        }
                        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(24.0f) + size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = (size2 / 5) << 1;
                if (i3 < 0) {
                }
                f = i3;
                if (getOffsetY() != f) {
                    nz0Var.K = true;
                    setOffsetY(f);
                    nz0Var.K = false;
                    nz0Var.Y0 = false;
                }
                if (!nz0Var.i0) {
                    Point point22 = an.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!nz0Var.i0) {
                }
                if (jz0Var != null) {
                    size -= jz0Var.getTotalHeight();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(24.0f) + size, TLObject.FLAG_30));
            default:
                m52 m52Var = (m52) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - m52Var.d.N0()) - an.M(84.0f)) + m52Var.e0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((nz0) this.h0).K) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // l52, android.view.View
    public final void setTranslationY(float f) {
        switch (this.g0) {
            case 0:
                super.setTranslationY(f);
                nz0 nz0Var = (nz0) this.h0;
                ss0 ss0Var = nz0Var.r0;
                if (ss0Var != null) {
                    ss0Var.setTranslationY(an.M(24.0f) + f);
                }
                FrameLayout frameLayout = nz0Var.u0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(nz0Var.x.getTranslationY() + an.Y1(nz0Var.k0, a.getCurrentActionBarHeight() - an.M(24.0f), an.M(70.0f) + nz0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
