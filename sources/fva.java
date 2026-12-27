// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fva extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fva(bwa bwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bwaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                bwa bwaVar = this.b;
                eo0 eo0Var = bwaVar.Q2;
                eo0Var.setBounds(0, (int) bwaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                eo0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, bwaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
                bwa bwaVar = this.b;
                fva fvaVar = bwaVar.l1;
                float f = bwaVar.p2;
                if (f != 0.0f && f != fvaVar.getTop() + bwaVar.p2) {
                    ValueAnimator valueAnimator = bwaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = bwaVar.p2 - (fvaVar.getTop() + bwaVar.o2);
                    bwaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    bwaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new gfa(this, (byte) 9));
                    bwaVar.q2.setInterpolator(c93.f);
                    bwaVar.q2.setDuration(200L);
                    bwaVar.q2.start();
                    bwaVar.p2 = 0.0f;
                }
                bwaVar.M1[1].setTranslationY((-(fvaVar.getMeasuredHeight() - an.M(48.0f))) + bwaVar.o2 + bwaVar.n2 + ((1.0f - getAlpha()) * (fvaVar.getMeasuredHeight() - an.M(48.0f))));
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
                accessibilityNodeInfo.setText(oo6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
