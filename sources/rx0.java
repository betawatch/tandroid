// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class rx0 extends v32 {
    public final /* synthetic */ byte d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rx0(byte b, Context context, Object obj) {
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
                ay0 ay0Var = (ay0) obj;
                wx0 wx0Var = ay0Var.n0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!ul.Q1()) {
                    Point point = ul.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !ay0Var.e0 && ay0Var.V0) {
                            ay0Var.H = true;
                            setOffsetY(f);
                            ay0Var.H = false;
                            ay0Var.V0 = false;
                        }
                        if (!ay0Var.f0 && ul.Q1() && !ul.E && !ul.P1()) {
                            Point point2 = ul.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!ay0Var.f0) {
                            size = (size - ul.m) - a.getCurrentActionBarHeight();
                        }
                        if (wx0Var != null && wx0Var.getTotalHeight() > 0) {
                            size -= wx0Var.getTotalHeight();
                        }
                        super.onMeasure(i, er8.B(24.0f, size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = (size2 / 5) << 1;
                if (i3 < 0) {
                }
                f = i3;
                if (getOffsetY() != f) {
                    ay0Var.H = true;
                    setOffsetY(f);
                    ay0Var.H = false;
                    ay0Var.V0 = false;
                }
                if (!ay0Var.f0) {
                    Point point22 = ul.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!ay0Var.f0) {
                }
                if (wx0Var != null) {
                    size -= wx0Var.getTotalHeight();
                }
                super.onMeasure(i, er8.B(24.0f, size, TLObject.FLAG_30));
            default:
                w32 w32Var = (w32) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - w32Var.d.N0()) - ul.M(84.0f)) + w32Var.b0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((ay0) this.e0).H) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // v32, android.view.View
    public final void setTranslationY(float f) {
        switch (this.d0) {
            case 0:
                super.setTranslationY(f);
                ay0 ay0Var = (ay0) this.e0;
                br0 br0Var = ay0Var.o0;
                if (br0Var != null) {
                    br0Var.setTranslationY(ul.M(24.0f) + f);
                }
                FrameLayout frameLayout = ay0Var.r0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(ay0Var.x.getTranslationY() + ul.W1(ay0Var.h0, a.getCurrentActionBarHeight() - ul.M(24.0f), ul.M(70.0f) + ay0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
