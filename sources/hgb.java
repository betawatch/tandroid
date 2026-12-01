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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class hgb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ ugb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hgb(ugb ugbVar, Activity activity) {
        super(activity);
        this.d = ugbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || gl.m0) {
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
        em0 em0Var = this.d.s0;
        if (em0Var != null) {
            em0Var.g(this, this.c);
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
            int M = i6 - gl.M(120.0f);
            int M2 = gl.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - gl.M(40.0f);
            int M4 = i6 - gl.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ugb ugbVar = this.d;
        dd8 dd8Var = ugbVar.G1;
        if (dd8Var != null) {
            float measuredWidth = dd8Var.getMeasuredWidth();
            float measuredHeight = ugbVar.G1.getMeasuredHeight();
            qa9 qa9Var = dd8Var.e;
            qa9Var.a = 0.0f;
            qa9Var.b = 0.0f;
            qa9Var.c = measuredWidth;
            qa9Var.d = measuredHeight;
        }
        bd8 bd8Var = ugbVar.F1;
        if (bd8Var != null) {
            float measuredWidth2 = bd8Var.getMeasuredWidth();
            float measuredHeight2 = ugbVar.F1.getMeasuredHeight();
            pra praVar = bd8Var.d;
            praVar.a = measuredWidth2;
            praVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qgb qgbVar = this.d.w2;
        if (qgbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        qgbVar.h(motionEvent);
        return true;
    }
}
