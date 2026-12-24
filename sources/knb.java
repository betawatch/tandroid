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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class knb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ xnb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public knb(xnb xnbVar, Activity activity) {
        super(activity);
        this.d = xnbVar;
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
        an0 an0Var = this.d.s0;
        if (an0Var != null) {
            an0Var.g(this, this.c);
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
        xnb xnbVar = this.d;
        bj8 bj8Var = xnbVar.G1;
        if (bj8Var != null) {
            float measuredWidth = bj8Var.getMeasuredWidth();
            float measuredHeight = xnbVar.G1.getMeasuredHeight();
            yg9 yg9Var = bj8Var.e;
            yg9Var.a = 0.0f;
            yg9Var.b = 0.0f;
            yg9Var.c = measuredWidth;
            yg9Var.d = measuredHeight;
        }
        zi8 zi8Var = xnbVar.F1;
        if (zi8Var != null) {
            float measuredWidth2 = zi8Var.getMeasuredWidth();
            float measuredHeight2 = xnbVar.F1.getMeasuredHeight();
            jya jyaVar = zi8Var.d;
            jyaVar.a = measuredWidth2;
            jyaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        unb unbVar = this.d.w2;
        if (unbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        unbVar.h(motionEvent);
        return true;
    }
}
