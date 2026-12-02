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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class igb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ vgb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public igb(vgb vgbVar, Activity activity) {
        super(activity);
        this.d = vgbVar;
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
        vgb vgbVar = this.d;
        ed8 ed8Var = vgbVar.G1;
        if (ed8Var != null) {
            float measuredWidth = ed8Var.getMeasuredWidth();
            float measuredHeight = vgbVar.G1.getMeasuredHeight();
            ra9 ra9Var = ed8Var.e;
            ra9Var.a = 0.0f;
            ra9Var.b = 0.0f;
            ra9Var.c = measuredWidth;
            ra9Var.d = measuredHeight;
        }
        cd8 cd8Var = vgbVar.F1;
        if (cd8Var != null) {
            float measuredWidth2 = cd8Var.getMeasuredWidth();
            float measuredHeight2 = vgbVar.F1.getMeasuredHeight();
            qra qraVar = cd8Var.d;
            qraVar.a = measuredWidth2;
            qraVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rgb rgbVar = this.d.w2;
        if (rgbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        rgbVar.h(motionEvent);
        return true;
    }
}
