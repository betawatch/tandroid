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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class etb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ qtb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public etb(qtb qtbVar, Activity activity) {
        super(activity);
        this.d = qtbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || cm.n0) {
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
            int M = i6 - cm.M(120.0f);
            int M2 = cm.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - cm.M(40.0f);
            int M4 = i6 - cm.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        qtb qtbVar = this.d;
        co8 co8Var = qtbVar.J1;
        if (co8Var != null) {
            float measuredWidth = co8Var.getMeasuredWidth();
            float measuredHeight = qtbVar.J1.getMeasuredHeight();
            yl9 yl9Var = co8Var.e;
            yl9Var.a = 0.0f;
            yl9Var.b = 0.0f;
            yl9Var.c = measuredWidth;
            yl9Var.d = measuredHeight;
        }
        ao8 ao8Var = qtbVar.I1;
        if (ao8Var != null) {
            float measuredWidth2 = ao8Var.getMeasuredWidth();
            float measuredHeight2 = qtbVar.I1.getMeasuredHeight();
            g4b g4bVar = ao8Var.d;
            g4bVar.a = measuredWidth2;
            g4bVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ntb ntbVar = this.d.z2;
        if (ntbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        ntbVar.h(motionEvent);
        return true;
    }
}
