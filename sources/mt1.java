// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mt1 extends FrameLayout {
    public float a;
    public float b;
    public final /* synthetic */ zv1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt1(zv1 zv1Var, Activity activity) {
        super(activity);
        this.c = zv1Var;
        setOnLongClickListener(new yt(this, (byte) 2));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zv1 zv1Var = this.c;
        if (view == zv1Var.P2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), bm.M(48.0f));
        }
        xxa[] xxaVarArr = zv1Var.T2;
        if (view != xxaVarArr[0] && view != xxaVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == zv1Var.P2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - bm.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        zv1 zv1Var = this.c;
        if (!zv1Var.Q2) {
            return;
        }
        int i3 = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = zv1Var.X2;
            if (i3 >= animatorSetArr.length) {
                zv1Var.Q2 = false;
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
        zv1 zv1Var = this.c;
        if (action == 1) {
            zv1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            zv1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
