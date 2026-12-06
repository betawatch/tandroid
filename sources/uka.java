// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uka extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qla b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uka(qla qlaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qlaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                qla qlaVar = this.b;
                lm0 lm0Var = qlaVar.N2;
                lm0Var.setBounds(0, (int) qlaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                lm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, qlaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                qla qlaVar = this.b;
                uka ukaVar = qlaVar.i1;
                float f = qlaVar.m2;
                if (f != 0.0f && f != ukaVar.getTop() + qlaVar.m2) {
                    ValueAnimator valueAnimator = qlaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = qlaVar.m2 - (ukaVar.getTop() + qlaVar.l2);
                    qlaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    qlaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new dba(this, (byte) 3));
                    qlaVar.n2.setInterpolator(n63.f);
                    qlaVar.n2.setDuration(200L);
                    qlaVar.n2.start();
                    qlaVar.m2 = 0.0f;
                }
                qlaVar.J1[1].setTranslationY((-(ukaVar.getMeasuredHeight() - ul.M(48.0f))) + qlaVar.l2 + qlaVar.k2 + ((1.0f - getAlpha()) * (ukaVar.getMeasuredHeight() - ul.M(48.0f))));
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
                accessibilityNodeInfo.setText(fg6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
