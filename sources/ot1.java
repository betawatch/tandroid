// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ot1 extends FrameLayout {
    public float a;
    public float b;
    public final /* synthetic */ cw1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot1(cw1 cw1Var, Activity activity) {
        super(activity);
        this.c = cw1Var;
        setOnLongClickListener(new mt(this, (byte) 2));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cw1 cw1Var = this.c;
        if (view == cw1Var.O2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), pl.M(48.0f));
        }
        ura[] uraVarArr = cw1Var.S2;
        if (view != uraVarArr[0] && view != uraVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == cw1Var.O2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - pl.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        cw1 cw1Var = this.c;
        if (!cw1Var.P2) {
            return;
        }
        int i3 = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = cw1Var.W2;
            if (i3 >= animatorSetArr.length) {
                cw1Var.P2 = false;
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
        cw1 cw1Var = this.c;
        if (action == 1) {
            cw1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            cw1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
