// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jka extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fla b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jka(fla flaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = flaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                fla flaVar = this.b;
                hm0 hm0Var = flaVar.N2;
                hm0Var.setBounds(0, (int) flaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                hm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, flaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                fla flaVar = this.b;
                jka jkaVar = flaVar.i1;
                float f = flaVar.m2;
                if (f != 0.0f && f != jkaVar.getTop() + flaVar.m2) {
                    ValueAnimator valueAnimator = flaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = flaVar.m2 - (jkaVar.getTop() + flaVar.l2);
                    flaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    flaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new saa(this, (byte) 3));
                    flaVar.n2.setInterpolator(j63.f);
                    flaVar.n2.setDuration(200L);
                    flaVar.n2.start();
                    flaVar.m2 = 0.0f;
                }
                flaVar.J1[1].setTranslationY((-(jkaVar.getMeasuredHeight() - pl.M(48.0f))) + flaVar.l2 + flaVar.k2 + ((1.0f - getAlpha()) * (jkaVar.getMeasuredHeight() - pl.M(48.0f))));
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
                accessibilityNodeInfo.setText(ag6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
