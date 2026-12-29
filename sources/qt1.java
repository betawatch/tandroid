// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qt1 extends FrameLayout {
    public float a;
    public float b;
    public final /* synthetic */ yv1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt1(yv1 yv1Var, Activity activity) {
        super(activity);
        this.c = yv1Var;
        setOnLongClickListener(new ku(this, (byte) 2));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yv1 yv1Var = this.c;
        if (view == yv1Var.S2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), nm.M(48.0f));
        }
        bwa[] bwaVarArr = yv1Var.W2;
        if (view != bwaVarArr[0] && view != bwaVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == yv1Var.S2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - nm.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        yv1 yv1Var = this.c;
        if (!yv1Var.T2) {
            return;
        }
        int i3 = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = yv1Var.a3;
            if (i3 >= animatorSetArr.length) {
                yv1Var.T2 = false;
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
        yv1 yv1Var = this.c;
        if (action == 1) {
            yv1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            yv1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
