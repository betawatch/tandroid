// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tma extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qna b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tma(qna qnaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qnaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                qna qnaVar = this.b;
                rm0 rm0Var = qnaVar.N2;
                rm0Var.setBounds(0, (int) qnaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                rm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, qnaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                qna qnaVar = this.b;
                tma tmaVar = qnaVar.i1;
                float f = qnaVar.m2;
                if (f != 0.0f && f != tmaVar.getTop() + qnaVar.m2) {
                    ValueAnimator valueAnimator = qnaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = qnaVar.m2 - (tmaVar.getTop() + qnaVar.l2);
                    qnaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    qnaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new aaa(this, (byte) 6));
                    qnaVar.n2.setInterpolator(f73.f);
                    qnaVar.n2.setDuration(200L);
                    qnaVar.n2.start();
                    qnaVar.m2 = 0.0f;
                }
                qnaVar.J1[1].setTranslationY((-(tmaVar.getMeasuredHeight() - bm.M(48.0f))) + qnaVar.l2 + qnaVar.k2 + ((1.0f - getAlpha()) * (tmaVar.getMeasuredHeight() - bm.M(48.0f))));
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
                accessibilityNodeInfo.setText(fi6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
