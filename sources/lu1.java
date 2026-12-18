// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lu1 extends FrameLayout {
    public float a;
    public float b;
    public final /* synthetic */ zw1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu1(zw1 zw1Var, Activity activity) {
        super(activity);
        this.c = zw1Var;
        setOnLongClickListener(new au(this, (byte) 2));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zw1 zw1Var = this.c;
        if (view == zw1Var.R2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), cm.M(48.0f));
        }
        t3b[] t3bVarArr = zw1Var.V2;
        if (view != t3bVarArr[0] && view != t3bVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == zw1Var.R2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - cm.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        zw1 zw1Var = this.c;
        if (!zw1Var.S2) {
            return;
        }
        int i3 = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = zw1Var.Z2;
            if (i3 >= animatorSetArr.length) {
                zw1Var.S2 = false;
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
        zw1 zw1Var = this.c;
        if (action == 1) {
            zw1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            zw1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
