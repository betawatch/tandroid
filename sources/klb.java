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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class klb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ xlb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public klb(xlb xlbVar, Activity activity) {
        super(activity);
        this.d = xlbVar;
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
        cn0 cn0Var = this.d.s0;
        if (cn0Var != null) {
            cn0Var.g(this, this.c);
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
        xlb xlbVar = this.d;
        kh8 kh8Var = xlbVar.G1;
        if (kh8Var != null) {
            float measuredWidth = kh8Var.getMeasuredWidth();
            float measuredHeight = xlbVar.G1.getMeasuredHeight();
            bf9 bf9Var = kh8Var.e;
            bf9Var.a = 0.0f;
            bf9Var.b = 0.0f;
            bf9Var.c = measuredWidth;
            bf9Var.d = measuredHeight;
        }
        ih8 ih8Var = xlbVar.F1;
        if (ih8Var != null) {
            float measuredWidth2 = ih8Var.getMeasuredWidth();
            float measuredHeight2 = xlbVar.F1.getMeasuredHeight();
            iwa iwaVar = ih8Var.d;
            iwaVar.a = measuredWidth2;
            iwaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tlb tlbVar = this.d.w2;
        if (tlbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        tlbVar.h(motionEvent);
        return true;
    }
}
