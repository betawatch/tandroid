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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class dfb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ qfb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfb(qfb qfbVar, Activity activity) {
        super(activity);
        this.d = qfbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || hl.m0) {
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
        tl0 tl0Var = this.d.s0;
        if (tl0Var != null) {
            tl0Var.g(this, this.c);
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
            int M = i6 - hl.M(120.0f);
            int M2 = hl.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - hl.M(40.0f);
            int M4 = i6 - hl.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        qfb qfbVar = this.d;
        ac8 ac8Var = qfbVar.G1;
        if (ac8Var != null) {
            float measuredWidth = ac8Var.getMeasuredWidth();
            float measuredHeight = qfbVar.G1.getMeasuredHeight();
            o99 o99Var = ac8Var.e;
            o99Var.a = 0.0f;
            o99Var.b = 0.0f;
            o99Var.c = measuredWidth;
            o99Var.d = measuredHeight;
        }
        yb8 yb8Var = qfbVar.F1;
        if (yb8Var != null) {
            float measuredWidth2 = yb8Var.getMeasuredWidth();
            float measuredHeight2 = qfbVar.F1.getMeasuredHeight();
            jqa jqaVar = yb8Var.d;
            jqaVar.a = measuredWidth2;
            jqaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mfb mfbVar = this.d.w2;
        if (mfbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        mfbVar.h(motionEvent);
        return true;
    }
}
