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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class feb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ seb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public feb(seb sebVar, Activity activity) {
        super(activity);
        this.d = sebVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || hm.m0) {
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
        tm0 tm0Var = this.d.s0;
        if (tm0Var != null) {
            tm0Var.g(this, this.c);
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
            int L = i6 - hm.L(120.0f);
            int L2 = hm.L(40.0f);
            Rect rect = this.a;
            rect.set(0, L, L2, i6);
            int L3 = i5 - hm.L(40.0f);
            int L4 = i6 - hm.L(120.0f);
            Rect rect2 = this.b;
            rect2.set(L3, L4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        seb sebVar = this.d;
        db8 db8Var = sebVar.G1;
        if (db8Var != null) {
            float measuredWidth = db8Var.getMeasuredWidth();
            float measuredHeight = sebVar.G1.getMeasuredHeight();
            p89 p89Var = db8Var.e;
            p89Var.a = 0.0f;
            p89Var.b = 0.0f;
            p89Var.c = measuredWidth;
            p89Var.d = measuredHeight;
        }
        bb8 bb8Var = sebVar.F1;
        if (bb8Var != null) {
            float measuredWidth2 = bb8Var.getMeasuredWidth();
            float measuredHeight2 = sebVar.F1.getMeasuredHeight();
            kpa kpaVar = bb8Var.d;
            kpaVar.a = measuredWidth2;
            kpaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        oeb oebVar = this.d.w2;
        if (oebVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        oebVar.h(motionEvent);
        return true;
    }
}
