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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ahb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ nhb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahb(nhb nhbVar, Activity activity) {
        super(activity);
        this.d = nhbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || ol.m0) {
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
        qm0 qm0Var = this.d.s0;
        if (qm0Var != null) {
            qm0Var.g(this, this.c);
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
            int M = i6 - ol.M(120.0f);
            int M2 = ol.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - ol.M(40.0f);
            int M4 = i6 - ol.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        nhb nhbVar = this.d;
        td8 td8Var = nhbVar.G1;
        if (td8Var != null) {
            float measuredWidth = td8Var.getMeasuredWidth();
            float measuredHeight = nhbVar.G1.getMeasuredHeight();
            ib9 ib9Var = td8Var.e;
            ib9Var.a = 0.0f;
            ib9Var.b = 0.0f;
            ib9Var.c = measuredWidth;
            ib9Var.d = measuredHeight;
        }
        rd8 rd8Var = nhbVar.F1;
        if (rd8Var != null) {
            float measuredWidth2 = rd8Var.getMeasuredWidth();
            float measuredHeight2 = nhbVar.F1.getMeasuredHeight();
            fsa fsaVar = rd8Var.d;
            fsaVar.a = measuredWidth2;
            fsaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jhb jhbVar = this.d.w2;
        if (jhbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        jhbVar.h(motionEvent);
        return true;
    }
}
