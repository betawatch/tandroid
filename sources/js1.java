// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class js1 extends FrameLayout {
    public float a;
    public float b;
    public final /* synthetic */ ku1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js1(ku1 ku1Var, Activity activity) {
        super(activity);
        this.c = ku1Var;
        setOnLongClickListener(new lu(this, (byte) 2));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ku1 ku1Var = this.c;
        if (view == ku1Var.S2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), pm.M(48.0f));
        }
        nka[] nkaVarArr = ku1Var.W2;
        if (view != nkaVarArr[0] && view != nkaVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == ku1Var.S2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - pm.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ku1 ku1Var = this.c;
        if (!ku1Var.T2) {
            return;
        }
        int i3 = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = ku1Var.a3;
            if (i3 >= animatorSetArr.length) {
                ku1Var.T2 = false;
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
        ku1 ku1Var = this.c;
        if (action == 1) {
            ku1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            ku1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
