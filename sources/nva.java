// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nva extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jwa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nva(jwa jwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jwaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                jwa jwaVar = this.b;
                ho0 ho0Var = jwaVar.Q2;
                ho0Var.setBounds(0, (int) jwaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                ho0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, jwaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
                jwa jwaVar = this.b;
                nva nvaVar = jwaVar.l1;
                float f = jwaVar.p2;
                if (f != 0.0f && f != nvaVar.getTop() + jwaVar.p2) {
                    ValueAnimator valueAnimator = jwaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = jwaVar.p2 - (nvaVar.getTop() + jwaVar.o2);
                    jwaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    jwaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new nfa(this, (byte) 9));
                    jwaVar.q2.setInterpolator(k93.f);
                    jwaVar.q2.setDuration(200L);
                    jwaVar.q2.start();
                    jwaVar.p2 = 0.0f;
                }
                jwaVar.M1[1].setTranslationY((-(nvaVar.getMeasuredHeight() - cn.M(48.0f))) + jwaVar.o2 + jwaVar.n2 + ((1.0f - getAlpha()) * (nvaVar.getMeasuredHeight() - cn.M(48.0f))));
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
                accessibilityNodeInfo.setText(uo6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
