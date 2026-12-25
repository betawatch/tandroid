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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class hub extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ uub d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hub(uub uubVar, Activity activity) {
        super(activity);
        this.d = uubVar;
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
        so0 so0Var = this.d.v0;
        if (so0Var != null) {
            so0Var.g(this, this.c);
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
        uub uubVar = this.d;
        oo8 oo8Var = uubVar.J1;
        if (oo8Var != null) {
            float measuredWidth = oo8Var.getMeasuredWidth();
            float measuredHeight = uubVar.J1.getMeasuredHeight();
            sm9 sm9Var = oo8Var.e;
            sm9Var.a = 0.0f;
            sm9Var.b = 0.0f;
            sm9Var.c = measuredWidth;
            sm9Var.d = measuredHeight;
        }
        mo8 mo8Var = uubVar.I1;
        if (mo8Var != null) {
            float measuredWidth2 = mo8Var.getMeasuredWidth();
            float measuredHeight2 = uubVar.I1.getMeasuredHeight();
            d5b d5bVar = mo8Var.d;
            d5bVar.a = measuredWidth2;
            d5bVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qub qubVar = this.d.z2;
        if (qubVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        qubVar.h(motionEvent);
        return true;
    }
}
