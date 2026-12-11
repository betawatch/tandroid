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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ojb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ bkb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ojb(bkb bkbVar, Activity activity) {
        super(activity);
        this.d = bkbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || am.n0) {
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
            int M = i6 - am.M(120.0f);
            int M2 = am.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - am.M(40.0f);
            int M4 = i6 - am.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        bkb bkbVar = this.d;
        fg8 fg8Var = bkbVar.G1;
        if (fg8Var != null) {
            float measuredWidth = fg8Var.getMeasuredWidth();
            float measuredHeight = bkbVar.G1.getMeasuredHeight();
            vd9 vd9Var = fg8Var.e;
            vd9Var.a = 0.0f;
            vd9Var.b = 0.0f;
            vd9Var.c = measuredWidth;
            vd9Var.d = measuredHeight;
        }
        dg8 dg8Var = bkbVar.F1;
        if (dg8Var != null) {
            float measuredWidth2 = dg8Var.getMeasuredWidth();
            float measuredHeight2 = bkbVar.F1.getMeasuredHeight();
            wua wuaVar = dg8Var.d;
            wuaVar.a = measuredWidth2;
            wuaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xjb xjbVar = this.d.w2;
        if (xjbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        xjbVar.h(motionEvent);
        return true;
    }
}
