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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class flb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ rlb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public flb(rlb rlbVar, Activity activity) {
        super(activity);
        this.d = rlbVar;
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
        rlb rlbVar = this.d;
        ui8 ui8Var = rlbVar.J1;
        if (ui8Var != null) {
            float measuredWidth = ui8Var.getMeasuredWidth();
            float measuredHeight = rlbVar.J1.getMeasuredHeight();
            ag9 ag9Var = ui8Var.e;
            ag9Var.a = 0.0f;
            ag9Var.b = 0.0f;
            ag9Var.c = measuredWidth;
            ag9Var.d = measuredHeight;
        }
        si8 si8Var = rlbVar.I1;
        if (si8Var != null) {
            float measuredWidth2 = si8Var.getMeasuredWidth();
            float measuredHeight2 = rlbVar.I1.getMeasuredHeight();
            owa owaVar = si8Var.d;
            owaVar.a = measuredWidth2;
            owaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        olb olbVar = this.d.z2;
        if (olbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        olbVar.h(motionEvent);
        return true;
    }
}
