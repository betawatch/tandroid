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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class oib extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ bjb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oib(bjb bjbVar, Activity activity) {
        super(activity);
        this.d = bjbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || pl.n0) {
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
        rm0 rm0Var = this.d.s0;
        if (rm0Var != null) {
            rm0Var.g(this, this.c);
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
            int M = i6 - pl.M(120.0f);
            int M2 = pl.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - pl.M(40.0f);
            int M4 = i6 - pl.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        bjb bjbVar = this.d;
        cf8 cf8Var = bjbVar.G1;
        if (cf8Var != null) {
            float measuredWidth = cf8Var.getMeasuredWidth();
            float measuredHeight = bjbVar.G1.getMeasuredHeight();
            rc9 rc9Var = cf8Var.e;
            rc9Var.a = 0.0f;
            rc9Var.b = 0.0f;
            rc9Var.c = measuredWidth;
            rc9Var.d = measuredHeight;
        }
        af8 af8Var = bjbVar.F1;
        if (af8Var != null) {
            float measuredWidth2 = af8Var.getMeasuredWidth();
            float measuredHeight2 = bjbVar.F1.getMeasuredHeight();
            sta staVar = af8Var.d;
            staVar.a = measuredWidth2;
            staVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xib xibVar = this.d.w2;
        if (xibVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        xibVar.h(motionEvent);
        return true;
    }
}
