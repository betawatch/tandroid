// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gha extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bia b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gha(bia biaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = biaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                bia biaVar = this.b;
                cn0 cn0Var = biaVar.Q2;
                cn0Var.setBounds(0, (int) biaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                cn0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, biaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
                bia biaVar = this.b;
                gha ghaVar = biaVar.l1;
                float f = biaVar.p2;
                if (f != 0.0f && f != ghaVar.getTop() + biaVar.p2) {
                    ValueAnimator valueAnimator = biaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = biaVar.p2 - (ghaVar.getTop() + biaVar.o2);
                    biaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    biaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new f2a(this, (byte) 9));
                    biaVar.q2.setInterpolator(t43.f);
                    biaVar.q2.setDuration(200L);
                    biaVar.q2.start();
                    biaVar.p2 = 0.0f;
                }
                biaVar.M1[1].setTranslationY((-(ghaVar.getMeasuredHeight() - pm.M(48.0f))) + biaVar.o2 + biaVar.n2 + ((1.0f - getAlpha()) * (ghaVar.getMeasuredHeight() - pm.M(48.0f))));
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
                accessibilityNodeInfo.setText(rf6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
