// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class at1 extends FrameLayout {
    public float a;
    public float b;
    public final /* synthetic */ ov1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(ov1 ov1Var, Activity activity) {
        super(activity);
        this.c = ov1Var;
        setOnLongClickListener(new xs(this, (byte) 2));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ov1 ov1Var = this.c;
        if (view == ov1Var.O2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), gl.M(48.0f));
        }
        era[] eraVarArr = ov1Var.S2;
        if (view != eraVarArr[0] && view != eraVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == ov1Var.O2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - gl.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ov1 ov1Var = this.c;
        if (!ov1Var.P2) {
            return;
        }
        int i3 = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = ov1Var.W2;
            if (i3 >= animatorSetArr.length) {
                ov1Var.P2 = false;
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
        ov1 ov1Var = this.c;
        if (action == 1) {
            ov1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            ov1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
