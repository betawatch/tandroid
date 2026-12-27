// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bv1 extends FrameLayout {
    public float a;
    public float b;
    public final /* synthetic */ qx1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv1(qx1 qx1Var, Activity activity) {
        super(activity);
        this.c = qx1Var;
        setOnLongClickListener(new yu(this, (byte) 2));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qx1 qx1Var = this.c;
        if (view == qx1Var.S2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), an.M(48.0f));
        }
        j4b[] j4bVarArr = qx1Var.W2;
        if (view != j4bVarArr[0] && view != j4bVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == qx1Var.S2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - an.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        qx1 qx1Var = this.c;
        if (!qx1Var.T2) {
            return;
        }
        int i3 = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = qx1Var.a3;
            if (i3 >= animatorSetArr.length) {
                qx1Var.T2 = false;
                return;
            }
            AnimatorSet animatorSet = animatorSetArr[i3];
            if (animatorSet != null) {
                animatorSet.start();
            }
            i3++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getY();
        int action = motionEvent.getAction();
        qx1 qx1Var = this.c;
        if (action == 1) {
            qx1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            qx1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
