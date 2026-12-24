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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gvb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ svb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gvb(svb svbVar, Activity activity) {
        super(activity);
        this.d = svbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || cn.n0) {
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
        to0 to0Var = this.d.v0;
        if (to0Var != null) {
            to0Var.g(this, this.c);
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
            int M = i6 - cn.M(120.0f);
            int M2 = cn.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - cn.M(40.0f);
            int M4 = i6 - cn.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        svb svbVar = this.d;
        op8 op8Var = svbVar.J1;
        if (op8Var != null) {
            float measuredWidth = op8Var.getMeasuredWidth();
            float measuredHeight = svbVar.J1.getMeasuredHeight();
            sn9 sn9Var = op8Var.e;
            sn9Var.a = 0.0f;
            sn9Var.b = 0.0f;
            sn9Var.c = measuredWidth;
            sn9Var.d = measuredHeight;
        }
        mp8 mp8Var = svbVar.I1;
        if (mp8Var != null) {
            float measuredWidth2 = mp8Var.getMeasuredWidth();
            float measuredHeight2 = svbVar.I1.getMeasuredHeight();
            c6b c6bVar = mp8Var.d;
            c6bVar.a = measuredWidth2;
            c6bVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pvb pvbVar = this.d.z2;
        if (pvbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        pvbVar.h(motionEvent);
        return true;
    }
}
