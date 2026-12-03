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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class bhb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ ohb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhb(ohb ohbVar, Activity activity) {
        super(activity);
        this.d = ohbVar;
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
        ohb ohbVar = this.d;
        ud8 ud8Var = ohbVar.G1;
        if (ud8Var != null) {
            float measuredWidth = ud8Var.getMeasuredWidth();
            float measuredHeight = ohbVar.G1.getMeasuredHeight();
            jb9 jb9Var = ud8Var.e;
            jb9Var.a = 0.0f;
            jb9Var.b = 0.0f;
            jb9Var.c = measuredWidth;
            jb9Var.d = measuredHeight;
        }
        sd8 sd8Var = ohbVar.F1;
        if (sd8Var != null) {
            float measuredWidth2 = sd8Var.getMeasuredWidth();
            float measuredHeight2 = ohbVar.F1.getMeasuredHeight();
            gsa gsaVar = sd8Var.d;
            gsaVar.a = measuredWidth2;
            gsaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        khb khbVar = this.d.w2;
        if (khbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        khbVar.h(motionEvent);
        return true;
    }
}
