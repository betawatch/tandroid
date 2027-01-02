// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sca extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lda b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sca(lda ldaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ldaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                lda ldaVar = this.b;
                zm0 zm0Var = ldaVar.Q2;
                zm0Var.setBounds(0, (int) ldaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                zm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, ldaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
                lda ldaVar = this.b;
                sca scaVar = ldaVar.l1;
                float f = ldaVar.p2;
                if (f != 0.0f && f != scaVar.getTop() + ldaVar.p2) {
                    ValueAnimator valueAnimator = ldaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = ldaVar.p2 - (scaVar.getTop() + ldaVar.o2);
                    ldaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    ldaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new vx9(this, (byte) 9));
                    ldaVar.q2.setInterpolator(q33.f);
                    ldaVar.q2.setDuration(200L);
                    ldaVar.q2.start();
                    ldaVar.p2 = 0.0f;
                }
                ldaVar.M1[1].setTranslationY((-(scaVar.getMeasuredHeight() - pm.M(48.0f))) + ldaVar.o2 + ldaVar.n2 + ((1.0f - getAlpha()) * (scaVar.getMeasuredHeight() - pm.M(48.0f))));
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
                accessibilityNodeInfo.setText(md6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
