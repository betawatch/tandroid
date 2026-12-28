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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class kjb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ xjb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kjb(xjb xjbVar, Activity activity) {
        super(activity);
        this.d = xjbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || nm.n0) {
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
        tn0 tn0Var = this.d.v0;
        if (tn0Var != null) {
            tn0Var.g(this, this.c);
        }
        canvas.drawRenderNode(this.c);
    }

    @Override // android.view.View
    public final void invalidate() {
        ValueAnimator valueAnimator = this.d.I;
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
            int M = i6 - nm.M(120.0f);
            int M2 = nm.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - nm.M(40.0f);
            int M4 = i6 - nm.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        xjb xjbVar = this.d;
        bh8 bh8Var = xjbVar.J1;
        if (bh8Var != null) {
            float measuredWidth = bh8Var.getMeasuredWidth();
            float measuredHeight = xjbVar.J1.getMeasuredHeight();
            ie9 ie9Var = bh8Var.e;
            ie9Var.a = 0.0f;
            ie9Var.b = 0.0f;
            ie9Var.c = measuredWidth;
            ie9Var.d = measuredHeight;
        }
        zg8 zg8Var = xjbVar.I1;
        if (zg8Var != null) {
            float measuredWidth2 = zg8Var.getMeasuredWidth();
            float measuredHeight2 = xjbVar.I1.getMeasuredHeight();
            uua uuaVar = zg8Var.d;
            uuaVar.a = measuredWidth2;
            uuaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tjb tjbVar = this.d.z2;
        if (tjbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        tjbVar.h(motionEvent);
        return true;
    }
}
