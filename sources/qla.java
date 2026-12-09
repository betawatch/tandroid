// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qla extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nma b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qla(nma nmaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = nmaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                nma nmaVar = this.b;
                qm0 qm0Var = nmaVar.N2;
                qm0Var.setBounds(0, (int) nmaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                qm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, nmaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                nma nmaVar = this.b;
                qla qlaVar = nmaVar.i1;
                float f = nmaVar.m2;
                if (f != 0.0f && f != qlaVar.getTop() + nmaVar.m2) {
                    ValueAnimator valueAnimator = nmaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = nmaVar.m2 - (qlaVar.getTop() + nmaVar.l2);
                    nmaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    nmaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new y8a(this, (byte) 7));
                    nmaVar.n2.setInterpolator(t63.f);
                    nmaVar.n2.setDuration(200L);
                    nmaVar.n2.start();
                    nmaVar.m2 = 0.0f;
                }
                nmaVar.J1[1].setTranslationY((-(qlaVar.getMeasuredHeight() - bm.M(48.0f))) + nmaVar.l2 + nmaVar.k2 + ((1.0f - getAlpha()) * (qlaVar.getMeasuredHeight() - bm.M(48.0f))));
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
                accessibilityNodeInfo.setText(kh6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
