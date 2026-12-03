// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class cja extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zja b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cja(zja zjaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zjaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                zja zjaVar = this.b;
                hm0 hm0Var = zjaVar.N2;
                hm0Var.setBounds(0, (int) zjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                hm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, zjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                zja zjaVar = this.b;
                cja cjaVar = zjaVar.i1;
                float f = zjaVar.m2;
                if (f != 0.0f && f != cjaVar.getTop() + zjaVar.m2) {
                    ValueAnimator valueAnimator = zjaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = zjaVar.m2 - (cjaVar.getTop() + zjaVar.l2);
                    zjaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    zjaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new p89(this, (byte) 29));
                    zjaVar.n2.setInterpolator(k63.f);
                    zjaVar.n2.setDuration(200L);
                    zjaVar.n2.start();
                    zjaVar.m2 = 0.0f;
                }
                zjaVar.J1[1].setTranslationY((-(cjaVar.getMeasuredHeight() - pl.M(48.0f))) + zjaVar.l2 + zjaVar.k2 + ((1.0f - getAlpha()) * (cjaVar.getMeasuredHeight() - pl.M(48.0f))));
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
                accessibilityNodeInfo.setText(qf6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
