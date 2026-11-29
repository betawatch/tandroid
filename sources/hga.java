// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hga extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dha b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hga(dha dhaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = dhaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                dha dhaVar = this.b;
                jm0 jm0Var = dhaVar.R2;
                jm0Var.setBounds(0, (int) dhaVar.p2, getMeasuredWidth(), getMeasuredHeight());
                jm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, dhaVar.p2, getMeasuredWidth(), getMeasuredHeight());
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
                dha dhaVar = this.b;
                hga hgaVar = dhaVar.m1;
                float f = dhaVar.q2;
                if (f != 0.0f && f != hgaVar.getTop() + dhaVar.q2) {
                    ValueAnimator valueAnimator = dhaVar.r2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = dhaVar.q2 - (hgaVar.getTop() + dhaVar.p2);
                    dhaVar.p2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    dhaVar.r2 = ofFloat;
                    ofFloat.addUpdateListener(new o69(this, (byte) 27));
                    dhaVar.r2.setInterpolator(r53.f);
                    dhaVar.r2.setDuration(200L);
                    dhaVar.r2.start();
                    dhaVar.q2 = 0.0f;
                }
                dhaVar.N1[1].setTranslationY((-(hgaVar.getMeasuredHeight() - hm.L(48.0f))) + dhaVar.p2 + dhaVar.o2 + ((1.0f - getAlpha()) * (hgaVar.getMeasuredHeight() - hm.L(48.0f))));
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
                accessibilityNodeInfo.setText(nd6.G(this.b.P1.m(), "AccDescrShareInChats", new Object[0]));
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
                    this.b.N1[1].setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
