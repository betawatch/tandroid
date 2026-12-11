// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tt1 extends FrameLayout {
    public float a;
    public float b;
    public final /* synthetic */ hw1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(hw1 hw1Var, Activity activity) {
        super(activity);
        this.c = hw1Var;
        setOnLongClickListener(new xt(this, (byte) 2));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hw1 hw1Var = this.c;
        if (view == hw1Var.O2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), am.M(48.0f));
        }
        kua[] kuaVarArr = hw1Var.S2;
        if (view != kuaVarArr[0] && view != kuaVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == hw1Var.O2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - am.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hw1 hw1Var = this.c;
        if (!hw1Var.P2) {
            return;
        }
        int i3 = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = hw1Var.W2;
            if (i3 >= animatorSetArr.length) {
                hw1Var.P2 = false;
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
        hw1 hw1Var = this.c;
        if (action == 1) {
            hw1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            hw1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
