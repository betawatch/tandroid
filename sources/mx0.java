// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class mx0 extends r32 {
    public final /* synthetic */ byte d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mx0(byte b, Context context, Object obj) {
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
                vx0 vx0Var = (vx0) obj;
                rx0 rx0Var = vx0Var.n0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!pl.Q1()) {
                    Point point = pl.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !vx0Var.e0 && vx0Var.V0) {
                            vx0Var.H = true;
                            setOffsetY(f);
                            vx0Var.H = false;
                            vx0Var.V0 = false;
                        }
                        if (!vx0Var.f0 && pl.Q1() && !pl.E && !pl.P1()) {
                            Point point2 = pl.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!vx0Var.f0) {
                            size = (size - pl.m) - a.getCurrentActionBarHeight();
                        }
                        if (rx0Var != null && rx0Var.getTotalHeight() > 0) {
                            size -= rx0Var.getTotalHeight();
                        }
                        super.onMeasure(i, op8.E(24.0f, size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = (size2 / 5) << 1;
                if (i3 < 0) {
                }
                f = i3;
                if (getOffsetY() != f) {
                    vx0Var.H = true;
                    setOffsetY(f);
                    vx0Var.H = false;
                    vx0Var.V0 = false;
                }
                if (!vx0Var.f0) {
                    Point point22 = pl.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!vx0Var.f0) {
                }
                if (rx0Var != null) {
                    size -= rx0Var.getTotalHeight();
                }
                super.onMeasure(i, op8.E(24.0f, size, TLObject.FLAG_30));
            default:
                s32 s32Var = (s32) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - s32Var.d.N0()) - pl.M(84.0f)) + s32Var.b0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((vx0) this.e0).H) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // r32, android.view.View
    public final void setTranslationY(float f) {
        switch (this.d0) {
            case 0:
                super.setTranslationY(f);
                vx0 vx0Var = (vx0) this.e0;
                wq0 wq0Var = vx0Var.o0;
                if (wq0Var != null) {
                    wq0Var.setTranslationY(pl.M(24.0f) + f);
                }
                FrameLayout frameLayout = vx0Var.r0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(vx0Var.x.getTranslationY() + pl.W1(vx0Var.h0, a.getCurrentActionBarHeight() - pl.M(24.0f), pl.M(70.0f) + vx0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
