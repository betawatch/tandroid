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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class beb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ neb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public beb(neb nebVar, Activity activity) {
        super(activity);
        this.d = nebVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || pm.n0) {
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
        nn0 nn0Var = this.d.v0;
        if (nn0Var != null) {
            nn0Var.g(this, this.c);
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
            int M = i6 - pm.M(120.0f);
            int M2 = pm.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - pm.M(40.0f);
            int M4 = i6 - pm.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        neb nebVar = this.d;
        yd8 yd8Var = nebVar.J1;
        if (yd8Var != null) {
            float measuredWidth = yd8Var.getMeasuredWidth();
            float measuredHeight = nebVar.J1.getMeasuredHeight();
            pa9 pa9Var = yd8Var.e;
            pa9Var.a = 0.0f;
            pa9Var.b = 0.0f;
            pa9Var.c = measuredWidth;
            pa9Var.d = measuredHeight;
        }
        wd8 wd8Var = nebVar.I1;
        if (wd8Var != null) {
            float measuredWidth2 = wd8Var.getMeasuredWidth();
            float measuredHeight2 = nebVar.I1.getMeasuredHeight();
            xpa xpaVar = wd8Var.d;
            xpaVar.a = measuredWidth2;
            xpaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        keb kebVar = this.d.z2;
        if (kebVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        kebVar.h(motionEvent);
        return true;
    }
}
