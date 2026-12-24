// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nwa extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nwa(jxa jxaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jxaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                jxa jxaVar = this.b;
                io0 io0Var = jxaVar.Q2;
                io0Var.setBounds(0, (int) jxaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                io0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, jxaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
                jxa jxaVar = this.b;
                nwa nwaVar = jxaVar.l1;
                float f = jxaVar.p2;
                if (f != 0.0f && f != nwaVar.getTop() + jxaVar.p2) {
                    ValueAnimator valueAnimator = jxaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = jxaVar.p2 - (nwaVar.getTop() + jxaVar.o2);
                    jxaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    jxaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new mia(this, (byte) 8));
                    jxaVar.q2.setInterpolator(m93.f);
                    jxaVar.q2.setDuration(200L);
                    jxaVar.q2.start();
                    jxaVar.p2 = 0.0f;
                }
                jxaVar.M1[1].setTranslationY((-(nwaVar.getMeasuredHeight() - cn.M(48.0f))) + jxaVar.o2 + jxaVar.n2 + ((1.0f - getAlpha()) * (nwaVar.getMeasuredHeight() - cn.M(48.0f))));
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
                accessibilityNodeInfo.setText(xo6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
