// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fwa extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bxa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fwa(bxa bxaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bxaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                bxa bxaVar = this.b;
                eo0 eo0Var = bxaVar.Q2;
                eo0Var.setBounds(0, (int) bxaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                eo0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, bxaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
                bxa bxaVar = this.b;
                fwa fwaVar = bxaVar.l1;
                float f = bxaVar.p2;
                if (f != 0.0f && f != fwaVar.getTop() + bxaVar.p2) {
                    ValueAnimator valueAnimator = bxaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = bxaVar.p2 - (fwaVar.getTop() + bxaVar.o2);
                    bxaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    bxaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new fga(this, (byte) 9));
                    bxaVar.q2.setInterpolator(d93.f);
                    bxaVar.q2.setDuration(200L);
                    bxaVar.q2.start();
                    bxaVar.p2 = 0.0f;
                }
                bxaVar.M1[1].setTranslationY((-(fwaVar.getMeasuredHeight() - an.M(48.0f))) + bxaVar.o2 + bxaVar.n2 + ((1.0f - getAlpha()) * (fwaVar.getMeasuredHeight() - an.M(48.0f))));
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
                accessibilityNodeInfo.setText(qo6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
                    this.b.M1[1].setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
