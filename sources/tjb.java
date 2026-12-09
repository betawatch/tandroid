// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class tjb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ gkb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tjb(gkb gkbVar, Activity activity) {
        super(activity);
        this.d = gkbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || bm.n0) {
            z = false;
            canvas2 = canvas;
        } else {
            RenderNode renderNode = this.c;
            if (renderNode == null) {
                renderNode = new RenderNode("StoryRecorder.PreviewView");
                this.c = renderNode;
            }
            renderNode.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = this.c.beginRecording();
            z = true;
        }
        super.dispatchDraw(canvas2);
        if (!z || i < 31) {
            return;
        }
        this.c.endRecording();
        bn0 bn0Var = this.d.s0;
        if (bn0Var != null) {
            bn0Var.g(this, this.c);
        }
        canvas.drawRenderNode(this.c);
    }

    @Override // android.view.View
    public final void invalidate() {
        ValueAnimator valueAnimator = this.d.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            int M = i6 - bm.M(120.0f);
            int M2 = bm.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - bm.M(40.0f);
            int M4 = i6 - bm.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        gkb gkbVar = this.d;
        og8 og8Var = gkbVar.G1;
        if (og8Var != null) {
            float measuredWidth = og8Var.getMeasuredWidth();
            float measuredHeight = gkbVar.G1.getMeasuredHeight();
            ee9 ee9Var = og8Var.e;
            ee9Var.a = 0.0f;
            ee9Var.b = 0.0f;
            ee9Var.c = measuredWidth;
            ee9Var.d = measuredHeight;
        }
        mg8 mg8Var = gkbVar.F1;
        if (mg8Var != null) {
            float measuredWidth2 = mg8Var.getMeasuredWidth();
            float measuredHeight2 = gkbVar.F1.getMeasuredHeight();
            cva cvaVar = mg8Var.d;
            cvaVar.a = measuredWidth2;
            cvaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ckb ckbVar = this.d.w2;
        if (ckbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        ckbVar.h(motionEvent);
        return true;
    }
}
