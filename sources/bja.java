// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bja extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yja b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bja(yja yjaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = yjaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                yja yjaVar = this.b;
                gm0 gm0Var = yjaVar.N2;
                gm0Var.setBounds(0, (int) yjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                gm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, yjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                yja yjaVar = this.b;
                bja bjaVar = yjaVar.i1;
                float f = yjaVar.m2;
                if (f != 0.0f && f != bjaVar.getTop() + yjaVar.m2) {
                    ValueAnimator valueAnimator = yjaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = yjaVar.m2 - (bjaVar.getTop() + yjaVar.l2);
                    yjaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    yjaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new o89(this, (byte) 29));
                    yjaVar.n2.setInterpolator(j63.f);
                    yjaVar.n2.setDuration(200L);
                    yjaVar.n2.start();
                    yjaVar.m2 = 0.0f;
                }
                yjaVar.J1[1].setTranslationY((-(bjaVar.getMeasuredHeight() - ol.M(48.0f))) + yjaVar.l2 + yjaVar.k2 + ((1.0f - getAlpha()) * (bjaVar.getMeasuredHeight() - ol.M(48.0f))));
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(of6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                if (i != 0) {
                    this.b.J1[1].setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
