// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jv1 extends FrameLayout {
    public float a;
    public float b;
    public final /* synthetic */ yx1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv1(yx1 yx1Var, Activity activity) {
        super(activity);
        this.c = yx1Var;
        setOnLongClickListener(new av(this, (byte) 2));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yx1 yx1Var = this.c;
        if (view == yx1Var.S2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), cn.M(48.0f));
        }
        p5b[] p5bVarArr = yx1Var.W2;
        if (view != p5bVarArr[0] && view != p5bVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == yx1Var.S2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - cn.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        yx1 yx1Var = this.c;
        if (!yx1Var.T2) {
            return;
        }
        int i3 = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = yx1Var.a3;
            if (i3 >= animatorSetArr.length) {
                yx1Var.T2 = false;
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
        yx1 yx1Var = this.c;
        if (action == 1) {
            yx1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            yx1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
