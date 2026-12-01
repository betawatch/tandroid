// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lia extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ija b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lia(ija ijaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ijaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                ija ijaVar = this.b;
                ul0 ul0Var = ijaVar.N2;
                ul0Var.setBounds(0, (int) ijaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                ul0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, ijaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                ija ijaVar = this.b;
                lia liaVar = ijaVar.i1;
                float f = ijaVar.m2;
                if (f != 0.0f && f != liaVar.getTop() + ijaVar.m2) {
                    ValueAnimator valueAnimator = ijaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = ijaVar.m2 - (liaVar.getTop() + ijaVar.l2);
                    ijaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    ijaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new w79(this, (byte) 29));
                    ijaVar.n2.setInterpolator(q53.f);
                    ijaVar.n2.setDuration(200L);
                    ijaVar.n2.start();
                    ijaVar.m2 = 0.0f;
                }
                ijaVar.J1[1].setTranslationY((-(liaVar.getMeasuredHeight() - gl.M(48.0f))) + ijaVar.l2 + ijaVar.k2 + ((1.0f - getAlpha()) * (liaVar.getMeasuredHeight() - gl.M(48.0f))));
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
                accessibilityNodeInfo.setText(ve6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
